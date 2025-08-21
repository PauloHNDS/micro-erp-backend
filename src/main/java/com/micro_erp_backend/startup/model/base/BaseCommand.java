package com.micro_erp_backend.startup.model.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class BaseCommand {

    protected UUID code;

    protected boolean apagado = false;

}
