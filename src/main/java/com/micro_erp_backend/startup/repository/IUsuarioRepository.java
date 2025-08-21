package com.micro_erp_backend.startup.repository;

import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepository extends JpaRepository<UsuarioEntity,Long> {}
