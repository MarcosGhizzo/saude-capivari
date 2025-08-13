package br.com.sistemagerenciamento.service;

import br.com.sistemagerenciamento.domain.dto.ClienteDto;
import br.com.sistemagerenciamento.domain.dto.PedidoDto;
import br.com.sistemagerenciamento.domain.entity.Cliente;
import br.com.sistemagerenciamento.domain.entity.Pedido;
import br.com.sistemagerenciamento.repository.ClienteRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ExtendWith(MockitoExtension.class)

class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    @DisplayName("Usuario deve salvar no database!")
    public void deveSalvarCliente() {
        Pedido pedido1 = new Pedido();
        pedido1.setId(10L);

        Pedido pedido2 = new Pedido();
        pedido2.setId(20L);

        List<Pedido> pedidos = Arrays.asList(pedido1, pedido2);

        Cliente cliente = new Cliente(1L, "Marcos", "marcos@gmail.com", "CPF", pedidos);

        Mockito.when(clienteRepository.findAll())
                .thenReturn(Collections.singletonList(cliente));

        List<ClienteDto> clientes = clienteService.listarTodos();

        // Validação
        Assertions.assertEquals(1, clientes.size());
        Assertions.assertEquals("Marcos", clientes.get(0).getNome());
        Assertions.assertEquals(Arrays.asList(10L, 20L), clientes.get(0).getPedidos());
    }
}