package com.micro_erp_backend.startup.query.pedido;

import com.micro_erp_backend.startup.model.pedido.PedidoDTO;
import com.micro_erp_backend.startup.model.pedido.PedidoEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import com.micro_erp_backend.startup.repository.IPedidoRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;

@Service
public class PedidoQuery extends BaseQuery<PedidoDTO, PedidoEntity, IPedidoRepository> {
    public PedidoQuery(IPedidoRepository repository, EntityManager entityManager) {
        super(repository, entityManager, PedidoDTO.class, PedidoEntity.class);
    }
}
