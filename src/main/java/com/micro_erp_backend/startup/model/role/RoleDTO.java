package com.micro_erp_backend.startup.model.role;

import com.micro_erp_backend.startup.security.Permission;
import lombok.Getter;

@Getter
public class RoleDTO {

    private final Permission nome;

    public RoleDTO(RoleEntity roleEntity) {
        this.nome = roleEntity.getNome();
    }
}
