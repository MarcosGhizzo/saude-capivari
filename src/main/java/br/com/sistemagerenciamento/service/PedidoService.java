package br.com.sistemagerenciamento.service;

import br.com.sistemagerenciamento.domain.dto.PedidoDto;
import br.com.sistemagerenciamento.domain.entity.Cliente;
import br.com.sistemagerenciamento.domain.entity.Pedido;
import br.com.sistemagerenciamento.domain.entity.Produto;
import br.com.sistemagerenciamento.domain.mapper.PedidoMapper;
import br.com.sistemagerenciamento.domain.kafka.KafkaProducerService;
import br.com.sistemagerenciamento.repository.PedidoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final KafkaProducerService kafkaProducerService;

    public PedidoService(PedidoRepository pedidoRepository,
                         PedidoMapper pedidoMapper,
                         KafkaProducerService kafkaProducerService) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
        this.kafkaProducerService = kafkaProducerService;
    }

    @Transactional
    public PedidoDto criarPedido(PedidoDto pedidoDto) {
        Cliente cliente = new Cliente();
        cliente.setId(pedidoDto.getClienteId());

        List<Produto> produtos = pedidoDto.getProdutos().stream()
                .map(produtoId -> {
                    Produto produto = new Produto();
                    produto.setId(produtoId);
                    return produto;
                }).toList();

        Pedido pedido = pedidoMapper.toEntity(pedidoDto, cliente, produtos);
        Pedido salvo = pedidoRepository.save(pedido);

        return pedidoMapper.toDTO(salvo);
    }

    public List<PedidoDto> listarPedidos() {
        return pedidoRepository.findAll().stream()
                .map(pedidoMapper::toDTO)
                .toList();
    }

    public PedidoDto buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .map(pedidoMapper::toDTO)
                .orElse(null);
    }

    public boolean excluirPedido(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
