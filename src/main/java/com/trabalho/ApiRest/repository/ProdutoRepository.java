package com.trabalho.ApiRest.repository;

import com.trabalho.ApiRest.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
