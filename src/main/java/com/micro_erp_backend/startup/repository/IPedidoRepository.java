package com.micro_erp_backend.startup.repository;

import com.micro_erp_backend.startup.model.pedido.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPedidoRepository extends JpaRepository<PedidoEntity,Long> {}
