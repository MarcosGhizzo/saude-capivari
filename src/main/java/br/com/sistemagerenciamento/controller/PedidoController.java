package br.com.sistemagerenciamento.controller;

import br.com.sistemagerenciamento.domain.dto.PedidoDto;
import br.com.sistemagerenciamento.domain.kafka.KafkaProducerService;
import br.com.sistemagerenciamento.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final KafkaProducerService kafkaProducerService;

    public PedidoController(PedidoService pedidoService, KafkaProducerService kafkaProducerService) {
        this.pedidoService = pedidoService;
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/salvar")
    public ResponseEntity<PedidoDto> criarPedido(@RequestBody PedidoDto pedidoDto) {
        PedidoDto novoPedido = pedidoService.criarPedido(pedidoDto);
        kafkaProducerService.enviarPedidoCriado(novoPedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }

    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarPedidos() {
        List<PedidoDto> pedidos = pedidoService.listarPedidos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> buscarPorId(@PathVariable Long id) {
        PedidoDto pedido = pedidoService.buscarPorId(id);
        return pedido != null
                ? ResponseEntity.ok(pedido)
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPedido(@PathVariable Long id) {
        boolean removido = pedidoService.excluirPedido(id);
        return removido
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}


