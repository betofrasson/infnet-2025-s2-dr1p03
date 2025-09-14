package com.infnet.dr1tp03.repository;

import com.infnet.dr1tp03.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
