package com.infnet.dr1tp03.service;


import com.infnet.dr1tp03.model.Produto;
import com.infnet.dr1tp03.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto create(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto update(Produto produto) {
        Optional<Produto> localizado = produtoRepository.findById(produto.getId());
        UpdatedProduto(localizado, produto);
        return produtoRepository.save(localizado.get());
    }

    private void UpdatedProduto(Optional<Produto> localizado, Produto produto) {
        localizado.get().setDescricao(produto.getDescricao());
        localizado.get().setPreco(produto.getPreco());
        localizado.get().setQuantidade(produto.getQuantidade());
    }

    public void delete(Long id) {
        produtoRepository.deleteById(id);
    }

    public Produto getId(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.get();
    }

    public List<Produto> getAll() {
        return produtoRepository.findAll();
    }
}
