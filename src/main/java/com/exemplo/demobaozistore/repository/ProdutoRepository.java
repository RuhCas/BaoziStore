package com.exemplo.demobaozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.demobaozistore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	
}
