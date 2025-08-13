package br.com.sistemagerenciamento.domain.mapper;

import br.com.sistemagerenciamento.domain.dto.ProdutoDto;
import br.com.sistemagerenciamento.domain.entity.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public ProdutoDto toDTO(Produto produto) {
        if (produto == null) return null;

        return new ProdutoDto(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco()
        );
    }

    public Produto toEntity(ProdutoDto dto) {
        if (dto == null) return null;

        Produto produto = new Produto();
        produto.setId(dto.getId());
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());

        return produto;
    }
}

