package br.com.sistemagerenciamento.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoDto implements Serializable {

    private static final long serialVersionUID = -5927733390826975434L;

    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;

}
