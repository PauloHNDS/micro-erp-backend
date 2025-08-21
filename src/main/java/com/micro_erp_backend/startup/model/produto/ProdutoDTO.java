package com.micro_erp_backend.startup.model.produto;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import lombok.*;

import java.math.BigDecimal;

@Getter
public final class ProdutoDTO extends BaseDTO {

    private final String nome;

    private final String descricao;

    private final BigDecimal preco;

    private final int quantidadeEstoque;

    private final int quantidadeMinima;

    private final int quantidadeMaxima;

    public ProdutoDTO(ProdutoEntity produtoEntity) {

        super(produtoEntity);

        this.nome = produtoEntity.getNome();

        this.descricao = produtoEntity.getDescricao();

        this.preco = produtoEntity.getPreco();

        this.quantidadeEstoque = produtoEntity.getQuantidadeEstoque();

        this.quantidadeMinima = produtoEntity.getQuantidadeMinima();

        this.quantidadeMaxima = produtoEntity.getQuantidadeMaxima();
    }
}
