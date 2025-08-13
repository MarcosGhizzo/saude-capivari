package br.com.sistemagerenciamento.service;

import br.com.sistemagerenciamento.domain.dto.ProdutoDto;
import br.com.sistemagerenciamento.domain.entity.Produto;
import br.com.sistemagerenciamento.domain.mapper.ProdutoMapper;
import br.com.sistemagerenciamento.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoService(ProdutoRepository produtoRepository, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
        this.produtoMapper = produtoMapper;
    }

    @Transactional
    public ProdutoDto criarProduto(ProdutoDto produtoDto) {
        Produto produto = produtoMapper.toEntity(produtoDto);
        Produto salvo = produtoRepository.save(produto);
        return produtoMapper.toDTO(salvo);
    }

    public List<ProdutoDto> listarProdutos() {
        return produtoRepository.findAll().stream()
                .map(produtoMapper::toDTO)
                .toList();
    }

    public ProdutoDto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .map(produtoMapper::toDTO)
                .orElse(null);
    }

    public boolean excluirProduto(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

