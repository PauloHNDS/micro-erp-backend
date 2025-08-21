package com.micro_erp_backend.startup.model.pedido;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.cliente.ClienteCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoCommand extends BaseCommand {

    private LocalDate data;

    private ClienteCommand cliente;

    private List<PedidoProdutoCommand> itens = new ArrayList<>();

    private BigDecimal total;

}
