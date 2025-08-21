package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.model.produto.ProdutoEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "pedido_item")
public class PedidoProdutoEntity extends BaseEntity<PedidoProdutoCommand> {

    @ManyToOne
    private ProdutoEntity produto;

    private int quantidade;

    @Column(precision = 10, scale = 4, nullable = false)
    private BigDecimal valor;

    public PedidoProdutoEntity(PedidoProdutoCommand pedidoProdutoCommand) {
        super(pedidoProdutoCommand);

        this.produto = new ProdutoEntity(pedidoProdutoCommand.getProduto());

        this.quantidade = pedidoProdutoCommand.getQuantidade();

        this.valor = pedidoProdutoCommand.getValor();

    }

    @Override
    public void update(PedidoProdutoCommand pedidoProdutoCommand) {

        this.produto = new ProdutoEntity(pedidoProdutoCommand.getProduto());

        this.quantidade = pedidoProdutoCommand.getQuantidade();

        this.valor = pedidoProdutoCommand.getValor();

    }
}
