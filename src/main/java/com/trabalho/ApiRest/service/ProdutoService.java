package com.trabalho.ApiRest.service;

import com.trabalho.ApiRest.model.Produto;
import com.trabalho.ApiRest.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public void deletar(Long id) {
        if (!produtoRepository.existsById(id)){
            throw new RuntimeException("Produto não encontrado!");
        }

        produtoRepository.deleteById(id);
    }
}
