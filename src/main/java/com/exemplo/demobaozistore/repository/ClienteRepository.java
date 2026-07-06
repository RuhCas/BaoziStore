package com.exemplo.demobaozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.demobaozistore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}