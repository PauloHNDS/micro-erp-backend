package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.cliente.ClienteDTO;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
public final class PedidoDTO extends BaseDTO {

    private final LocalDate data;

    private final ClienteDTO cliente;

    private final List<PedidoProdutoDTO> itens;

    private final BigDecimal total;

    public PedidoDTO(PedidoEntity pedidoEntity) {

        super(pedidoEntity);

        this.data = pedidoEntity.getData();

        this.cliente = new ClienteDTO(pedidoEntity.getCliente());

        this.itens = pedidoEntity.getItens().stream().map(PedidoProdutoDTO::new).toList();

        this.total = pedidoEntity.getTotal();

    }
}
