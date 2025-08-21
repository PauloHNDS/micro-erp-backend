package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.model.cliente.ClienteEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Table(name = "pedido")
public final class PedidoEntity extends BaseEntity<PedidoCommand> {

    @Column(name = "data",nullable = false)
    private LocalDate data;

    @ManyToOne(fetch = FetchType.LAZY)
    private ClienteEntity cliente;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "pedido_id")
    private List<PedidoProdutoEntity> itens = new ArrayList<>();

    @Column(precision = 10, scale = 4, nullable = false)
    private BigDecimal total;

    public PedidoEntity(PedidoCommand pedidoCommand) {
        super(pedidoCommand);

        this.data = pedidoCommand.getData();

        this.cliente = new ClienteEntity(pedidoCommand.getCliente());

        this.itens = pedidoCommand.getItens().stream().map(PedidoProdutoEntity::new).toList();

    }

    @Override
    public void update(PedidoCommand pedidoCommand) {

        this.data = pedidoCommand.getData();

        this.cliente = new ClienteEntity(pedidoCommand.getCliente());

        this.itens = pedidoCommand.getItens().stream().map(PedidoProdutoEntity::new).toList();

    }
}
