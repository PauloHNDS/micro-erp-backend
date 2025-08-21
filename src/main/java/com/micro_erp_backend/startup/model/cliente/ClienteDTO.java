package com.micro_erp_backend.startup.model.cliente;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import lombok.*;

@Getter
@Setter
public final class ClienteDTO extends BaseDTO {

    private String nome;

    private String email;

    private String telefone;

    private String logradouro;

    private String numero;

    private String cidade;

    private String estado;

    private String bairro;

    public ClienteDTO(ClienteEntity clienteEntity) {
        super(clienteEntity);

        this.nome = clienteEntity.getNome();

        this.email = clienteEntity.getEmail();

        this.telefone = clienteEntity.getTelefone();

        this.logradouro = clienteEntity.getLogradouro();

        this.numero = clienteEntity.getNumero();

        this.cidade = clienteEntity.getCidade();

        this.estado = clienteEntity.getEstado();

        this.bairro = clienteEntity.getBairro();

    }
}
