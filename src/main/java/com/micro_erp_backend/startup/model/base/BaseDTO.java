package com.micro_erp_backend.startup.model.base;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public abstract class BaseDTO {

    protected UUID code;

    protected LocalDateTime criadoEm;

    protected LocalDateTime atualizadoEm;

    protected LocalDateTime apagadoEm;

    protected boolean apagado = false;

    public BaseDTO(BaseEntity baseEntity) {
        this.code = baseEntity.getCode();
        this.apagado = baseEntity.isApagado();
        this.apagadoEm = baseEntity.getApagadoEm();
        this.atualizadoEm = baseEntity.getAtualizadoEm();
        this.criadoEm = baseEntity.getCriadoEm();
    }
}
