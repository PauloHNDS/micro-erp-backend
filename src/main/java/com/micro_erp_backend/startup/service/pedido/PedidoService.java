package com.micro_erp_backend.startup.service.pedido;

import com.micro_erp_backend.startup.model.pedido.PedidoCommand;
import com.micro_erp_backend.startup.model.pedido.PedidoDTO;
import com.micro_erp_backend.startup.model.pedido.PedidoEntity;
import com.micro_erp_backend.startup.query.pedido.PedidoQuery;
import com.micro_erp_backend.startup.repository.IPedidoRepository;
import com.micro_erp_backend.startup.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class PedidoService extends BaseService<
        PedidoDTO,
        PedidoCommand,
        PedidoEntity,
        IPedidoRepository,
        PedidoQuery> {
    public PedidoService(PedidoQuery query, IPedidoRepository repository) {
        super(query, repository, PedidoEntity.class);
    }
}