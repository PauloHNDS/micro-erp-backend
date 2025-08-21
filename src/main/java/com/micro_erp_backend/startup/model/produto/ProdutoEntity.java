package com.micro_erp_backend.startup.model.produto;

import com.micro_erp_backend.startup.model.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "produto")
public final class ProdutoEntity extends BaseEntity<ProdutoCommand> {

    @Column(name = "nome",length = 100, nullable = false)
    private String nome;

    @Column(name = "descricao",length = 255, nullable = false)
    private String descricao;

    @Column(name = "preco",precision = 10,scale = 4, nullable = false)
    private BigDecimal preco;

    @Column(name = "quantidade_estoque",nullable = false)
    private int quantidadeEstoque;

    @Column(name = "quantidade_minima", nullable = false)
    private int quantidadeMinima;

    @Column(name = "quantidade_maxima",nullable = false)
    private int quantidadeMaxima;

    public ProdutoEntity(ProdutoCommand produtoCommand) {

        super(produtoCommand);

        this.nome = produtoCommand.getNome();

        this.descricao = produtoCommand.getDescricao();

        this.preco = produtoCommand.getPreco();

        this.quantidadeEstoque = produtoCommand.getQuantidadeEstoque();

        this.quantidadeMinima = produtoCommand.getQuantidadeMinima();

        this.quantidadeMaxima = produtoCommand.getQuantidadeMaxima();

    }

    @Override
    public void update(ProdutoCommand produtoCommand) {

        this.nome = produtoCommand.getNome();

        this.descricao = produtoCommand.getDescricao();

        this.preco = produtoCommand.getPreco();

        this.quantidadeEstoque = produtoCommand.getQuantidadeEstoque();

        this.quantidadeMinima = produtoCommand.getQuantidadeMinima();

        this.quantidadeMaxima = produtoCommand.getQuantidadeMaxima();

    }
}
