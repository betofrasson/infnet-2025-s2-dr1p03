package com.infnet.dr1tp03.controller;

import com.infnet.dr1tp03.model.Fornecedor;
import com.infnet.dr1tp03.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/fornecedores")
public class FornecedorController {
    @Autowired
    private FornecedorService fornecedorService;

    @PostMapping
    public ResponseEntity<Fornecedor> create(@RequestBody Fornecedor fornecedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fornecedorService.create(fornecedor));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Fornecedor> update(@PathVariable Long id, @RequestBody Fornecedor fornecedor) {
        fornecedor.setId(id);
        return ResponseEntity.ok().body(fornecedorService.update(fornecedor));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fornecedorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Fornecedor> get(@PathVariable Long id) {
        return ResponseEntity.ok().body(fornecedorService.getId(id));
    }

    @GetMapping
    public ResponseEntity<List<Fornecedor>> getAll() {
        return ResponseEntity.ok().body(fornecedorService.getAll());
    }
}
