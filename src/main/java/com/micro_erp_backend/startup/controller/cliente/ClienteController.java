package com.micro_erp_backend.startup.controller.cliente;

import com.micro_erp_backend.startup.controller.base.BaseController;
import com.micro_erp_backend.startup.model.cliente.ClienteCommand;
import com.micro_erp_backend.startup.model.cliente.ClienteDTO;
import com.micro_erp_backend.startup.model.cliente.ClienteEntity;
import com.micro_erp_backend.startup.query.cliente.ClienteQuery;
import com.micro_erp_backend.startup.repository.IClienteRepository;
import com.micro_erp_backend.startup.service.cliente.ClienteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "Clientes", description = "Endpoints para gerenciamento dos clientes")
@RestController
@RequestMapping("cliente")
public class ClienteController extends BaseController<
        ClienteDTO,
        ClienteCommand,
        ClienteEntity,
        IClienteRepository,
        ClienteQuery,
        ClienteService> {

    public ClienteController(ClienteQuery query, ClienteService service) {
        super(query, service);
    }
}
