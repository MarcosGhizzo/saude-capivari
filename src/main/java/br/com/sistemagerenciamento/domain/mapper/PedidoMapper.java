package br.com.sistemagerenciamento.domain.mapper;

import br.com.sistemagerenciamento.domain.dto.PedidoDto;
import br.com.sistemagerenciamento.domain.entity.Cliente;
import br.com.sistemagerenciamento.domain.entity.Pedido;
import br.com.sistemagerenciamento.domain.entity.Produto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoMapper {

    public PedidoDto toDTO(Pedido pedido) {
        if (pedido == null) return null;

        return new PedidoDto(
                pedido.getId(),
                pedido.getData(),
                pedido.getCliente() != null ? pedido.getCliente().getId() : null,
                pedido.getTotal(),
                pedido.getProdutos().stream()
                        .map(Produto::getId)
                        .toList()
        );
    }

    public Pedido toEntity(PedidoDto dto, Cliente cliente, List<Produto> produtos) {
        if (dto == null) return null;

        Pedido pedido = new Pedido();
        pedido.setId(dto.getId());
        pedido.setData(dto.getData());
        pedido.setCliente(cliente);
        pedido.setTotal(dto.getTotal());
        pedido.setProdutos(produtos);

        return pedido;
    }
}