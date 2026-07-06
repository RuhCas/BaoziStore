package com.exemplo.demobaozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.demobaozistore.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
	
}