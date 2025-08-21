package com.micro_erp_backend.startup.model.cliente;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Entity
@Table(name = "cliente")
public final class ClienteEntity extends BaseEntity<ClienteCommand> {

    @Column(name = "nome",length = 100, nullable = false)
    private String nome;

    @Column(name = "documento",length = 20, nullable = false)
    private String documento;

    @Enumerated(EnumType.STRING)
    @Column(name = "cliente_tipo",length = 20, nullable = false)
    private ClienteTipo clienteTipo;

    @Column(name = "email",length = 100, nullable = false)
    private String email;

    @Column(name = "telefone",length = 12, nullable = false)
    private String telefone;

    @Column(name = "logradouro",length = 100, nullable = false)
    private String logradouro;

    @Column(name = "numero",length = 20, nullable = false)
    private String numero;

    @Column(name = "cidade",length = 100, nullable = false)
    private String cidade;

    @Column(name = "estado",length = 100, nullable = false)
    private String estado;

    @Column(name = "bairro",length = 100, nullable = false)
    private String bairro;

    public ClienteEntity(ClienteCommand clienteCommand) {
        super(clienteCommand);

        this.nome = clienteCommand.getNome();

        this.documento = clienteCommand.getDocumento();

        this.clienteTipo = clienteCommand.getClienteTipo();

        this.email = clienteCommand.getEmail();

        this.telefone = clienteCommand.getTelefone();

        this.logradouro = clienteCommand.getLogradouro();

        this.numero = clienteCommand.getNumero();

        this.cidade = clienteCommand.getCidade();

        this.estado = clienteCommand.getEstado();

        this.bairro = clienteCommand.getBairro();

    }

    @Override
    public void update(ClienteCommand clienteCommand) {

        this.nome = clienteCommand.getNome();

        this.documento = clienteCommand.getDocumento();

        this.clienteTipo = clienteCommand.getClienteTipo();

        this.email = clienteCommand.getEmail();

        this.telefone = clienteCommand.getTelefone();

        this.logradouro = clienteCommand.getLogradouro();

        this.numero = clienteCommand.getNumero();

        this.cidade = clienteCommand.getCidade();

        this.estado = clienteCommand.getEstado();

        this.bairro = clienteCommand.getBairro();
    }

}
