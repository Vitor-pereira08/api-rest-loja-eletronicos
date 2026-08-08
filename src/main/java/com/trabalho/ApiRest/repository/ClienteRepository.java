package com.trabalho.ApiRest.repository;

import com.trabalho.ApiRest.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}