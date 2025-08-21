package com.micro_erp_backend.startup.model.produto;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public final class ProdutoCommand extends BaseCommand {

    private String nome;

    private String descricao;

    private BigDecimal preco;

    private int quantidadeEstoque;

    private int quantidadeMinima;

    private int quantidadeMaxima;

}
