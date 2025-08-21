package com.micro_erp_backend.startup.model.cliente;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public final class ClienteCommand extends BaseCommand {

    private String nome;

    private String documento;

    private ClienteTipo clienteTipo;

    private String email;

    private String telefone;

    private String logradouro;

    private String numero;

    private String cidade;

    private String estado;

    private String bairro;
}
