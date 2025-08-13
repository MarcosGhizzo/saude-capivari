package br.com.sistemagerenciamento.domain.mapper;

import br.com.sistemagerenciamento.domain.dto.ClienteDto;
import br.com.sistemagerenciamento.domain.entity.Cliente;
import br.com.sistemagerenciamento.domain.entity.Pedido;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDto toDTO(Cliente cliente) {
        if (cliente == null) return null;

        return new ClienteDto(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getDocumento(),
                cliente.getPedido().stream()
                        .map(Pedido::getId)
                        .toList()
        );
    }

    public static Cliente toEntity(ClienteDto dto) {
        if (dto == null) return null;

        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setDocumento(dto.getDocumento());
        return cliente;
    }

}
