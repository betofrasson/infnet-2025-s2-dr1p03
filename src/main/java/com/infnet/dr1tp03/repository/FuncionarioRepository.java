package com.infnet.dr1tp03.repository;

import com.infnet.dr1tp03.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
