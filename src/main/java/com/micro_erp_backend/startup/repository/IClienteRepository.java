package com.micro_erp_backend.startup.repository;

import com.micro_erp_backend.startup.model.cliente.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepository extends JpaRepository<ClienteEntity,Long> {}
