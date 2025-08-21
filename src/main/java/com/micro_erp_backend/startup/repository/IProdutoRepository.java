package com.micro_erp_backend.startup.repository;

import com.micro_erp_backend.startup.model.produto.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProdutoRepository extends JpaRepository<ProdutoEntity, Long> {}
