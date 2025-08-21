package com.micro_erp_backend.startup.model.role;

import com.micro_erp_backend.startup.security.Permission;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "role")
public final class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "nome",length = 100, nullable = false)
    private Permission nome;

    public RoleEntity() {
    }

    public RoleEntity(RoleCommand command) {
        this.nome = command.getNome();
    }
}
