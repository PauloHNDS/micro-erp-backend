package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.produto.ProdutoDTO;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class PedidoProdutoDTO extends BaseDTO {

    private final ProdutoDTO produto;

    private final int quantidade;

    private final BigDecimal valor;

    public PedidoProdutoDTO(PedidoProdutoEntity pedidoProdutoEntity) {

        super(pedidoProdutoEntity);

        this.produto = new ProdutoDTO(pedidoProdutoEntity.getProduto());

        this.quantidade = pedidoProdutoEntity.getQuantidade();

        this.valor = pedidoProdutoEntity.getValor();

    }
}
