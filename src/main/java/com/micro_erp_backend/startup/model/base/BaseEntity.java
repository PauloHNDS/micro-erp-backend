package com.micro_erp_backend.startup.model.base;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.NaturalId;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@MappedSuperclass
public abstract class BaseEntity<Command extends BaseCommand> implements IBaseEntityOperation<Command> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    protected Long id;

    @NaturalId
    @Column(name = "code", updatable = false)
    protected UUID code;

    @Column(name = "criado_em", updatable = false)
    protected LocalDateTime criadoEm;

    @Column(name = "atualizado_em")
    protected LocalDateTime atualizadoEm;

    @Column(name = "apagado_em")
    protected LocalDateTime apagadoEm;

    @Column(name = "apagado", nullable = false)
    protected boolean apagado = false;

    @PrePersist
    protected void beforeCreate() {
        criadoEm = LocalDateTime.now();
        atualizadoEm = LocalDateTime.now();
        code = UUID.randomUUID();
    }

    @PreUpdate
    protected void beforeUpdate() {
        atualizadoEm = LocalDateTime.now();
    }

    public BaseEntity() {}

    public BaseEntity(BaseCommand baseCommand) {
        this.code = baseCommand.getCode();
        this.apagado = baseCommand.isApagado();
    }

    @Override
    public void delete() {
        this.apagado = false;
        this.apagadoEm = LocalDateTime.now();
    }
}
