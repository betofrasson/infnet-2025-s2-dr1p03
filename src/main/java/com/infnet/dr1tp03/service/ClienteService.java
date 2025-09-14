package com.infnet.dr1tp03.service;

import com.infnet.dr1tp03.model.Cliente;
import com.infnet.dr1tp03.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente create(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente update(Cliente cliente) {
        Optional<Cliente> localizado = clienteRepository.findById(cliente.getId());
        UpdatedCliente(localizado, cliente);
        return clienteRepository.save(localizado.get());
    }

    private void UpdatedCliente(Optional<Cliente> localizado, Cliente cliente) {
        localizado.get().setNome(cliente.getNome());
        localizado.get().setEmail(cliente.getEmail());
        localizado.get().setTelefone(cliente.getTelefone());
    }

    public void delete(Long id) {
        clienteRepository.deleteById(id);
    }

    public Cliente getId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.get();
    }

    public List<Cliente> getAll() {
        return clienteRepository.findAll();
    }
}
