package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.produto.ProdutoCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoProdutoCommand extends BaseCommand {

    private ProdutoCommand produto;

    private int quantidade;

    private BigDecimal valor;


}
