package com.micro_erp_backend.startup.controller.pedido;

import com.micro_erp_backend.startup.controller.base.BaseController;
import com.micro_erp_backend.startup.model.pedido.PedidoCommand;
import com.micro_erp_backend.startup.model.pedido.PedidoDTO;
import com.micro_erp_backend.startup.model.pedido.PedidoEntity;
import com.micro_erp_backend.startup.query.pedido.PedidoQuery;
import com.micro_erp_backend.startup.repository.IPedidoRepository;
import com.micro_erp_backend.startup.service.pedido.PedidoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Pedido", description = "Endpoints para gerenciamento dos pedidos")
@RestController
@RequestMapping("pedido")
public class PedidoController extends BaseController <
        PedidoDTO,
        PedidoCommand,
        PedidoEntity,
        IPedidoRepository,
        PedidoQuery,
        PedidoService> {

    public PedidoController(PedidoQuery query, PedidoService service) {
        super(query, service);
    }
}
