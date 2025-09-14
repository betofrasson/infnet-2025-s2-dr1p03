package com.infnet.dr1tp03.service;

import com.infnet.dr1tp03.model.Fornecedor;
import com.infnet.dr1tp03.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fornecedorRepository;

    public Fornecedor create(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor update(Fornecedor fornecedor) {
        Optional<Fornecedor> localizado = fornecedorRepository.findById(fornecedor.getId());
        UpdatedFornecedor(localizado, fornecedor);
        return fornecedorRepository.save(localizado.get());
    }

    private void UpdatedFornecedor(Optional<Fornecedor> localizado, Fornecedor fornecedor) {
        localizado.get().setNome(fornecedor.getNome());
        localizado.get().setEmail(fornecedor.getEmail());
        localizado.get().setTelefone(fornecedor.getTelefone());
    }

    public void delete(Long id) {
        fornecedorRepository.deleteById(id);
    }

    public Fornecedor getId(Long id) {
        Optional<Fornecedor> fornecedor = fornecedorRepository.findById(id);
        return fornecedor.get();
    }

    public List<Fornecedor> getAll() {
        return fornecedorRepository.findAll();
    }
}
