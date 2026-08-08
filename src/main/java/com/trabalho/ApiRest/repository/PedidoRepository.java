package com.trabalho.ApiRest.repository;

import com.trabalho.ApiRest.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
