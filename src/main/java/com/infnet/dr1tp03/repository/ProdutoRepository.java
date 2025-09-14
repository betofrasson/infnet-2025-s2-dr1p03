package com.infnet.dr1tp03.repository;

import com.infnet.dr1tp03.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
