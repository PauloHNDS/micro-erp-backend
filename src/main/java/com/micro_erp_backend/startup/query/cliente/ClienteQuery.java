package com.micro_erp_backend.startup.query.cliente;

import com.micro_erp_backend.startup.model.cliente.ClienteDTO;
import com.micro_erp_backend.startup.model.cliente.ClienteEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import com.micro_erp_backend.startup.repository.IClienteRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;

@Service
public class ClienteQuery extends BaseQuery<ClienteDTO, ClienteEntity, IClienteRepository> {

    public ClienteQuery(IClienteRepository repository, EntityManager entityManager) {
        super(repository, entityManager, ClienteDTO.class, ClienteEntity.class);
    }

}
