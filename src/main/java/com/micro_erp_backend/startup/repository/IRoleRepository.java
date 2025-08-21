package com.micro_erp_backend.startup.repository;

import com.micro_erp_backend.startup.model.role.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRoleRepository extends JpaRepository<RoleEntity,Long> {
}
