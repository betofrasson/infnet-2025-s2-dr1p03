package com.infnet.dr1tp03.service;

import com.infnet.dr1tp03.model.Funcionario;
import com.infnet.dr1tp03.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public Funcionario create(Funcionario funcionario) {
        return funcionarioRepository.save(funcionario);
    }

    public Funcionario update(Funcionario funcionario) {
        Optional<Funcionario> localizado = funcionarioRepository.findById(funcionario.getId());
        UpdatedFuncionario(localizado, funcionario);
        return funcionarioRepository.save(localizado.get());
    }

    private void UpdatedFuncionario(Optional<Funcionario> localizado, Funcionario funcionario) {
        localizado.get().setNome(funcionario.getNome());
        localizado.get().setCargo(funcionario.getCargo());
        localizado.get().setSalario(funcionario.getSalario());
    }

    public void delete(Long id) {
        funcionarioRepository.deleteById(id);
    }

    public Funcionario getId(Long id) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
        return funcionario.get();
    }

    public List<Funcionario> getAll() {
        return funcionarioRepository.findAll();
    }
}
