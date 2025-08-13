package br.com.sistemagerenciamento.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDto implements Serializable {

    private static final long serialVersionUID = 627831329325028094L;

    private Long id;
    private LocalDate data;
    private Long clienteId;
    private BigDecimal total;
    private List<Long> produtos = new ArrayList<>();


}
