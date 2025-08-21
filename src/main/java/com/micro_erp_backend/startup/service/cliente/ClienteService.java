package com.micro_erp_backend.startup.service.cliente;

import com.micro_erp_backend.startup.model.cliente.ClienteCommand;
import com.micro_erp_backend.startup.model.cliente.ClienteDTO;
import com.micro_erp_backend.startup.model.cliente.ClienteEntity;
import com.micro_erp_backend.startup.query.cliente.ClienteQuery;
import com.micro_erp_backend.startup.repository.IClienteRepository;
import com.micro_erp_backend.startup.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ClienteService extends BaseService<
        ClienteDTO,
        ClienteCommand,
        ClienteEntity,
        IClienteRepository,
        ClienteQuery> {
    public ClienteService(ClienteQuery query, IClienteRepository repository) {
        super(query, repository, ClienteEntity.class);
    }
}
