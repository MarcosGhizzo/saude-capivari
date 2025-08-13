package br.com.sistemagerenciamento.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDto implements Serializable {

    private static final long serialVersionUID = 8693537262374793944L;

    private Long id;
    private String nome;
    private String email;
    private String documento;
    private List<Long> pedidos;

}
