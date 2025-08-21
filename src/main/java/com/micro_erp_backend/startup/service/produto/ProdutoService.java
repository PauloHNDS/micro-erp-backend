package com.micro_erp_backend.startup.service.produto;

import com.micro_erp_backend.startup.model.produto.ProdutoCommand;
import com.micro_erp_backend.startup.model.produto.ProdutoDTO;
import com.micro_erp_backend.startup.model.produto.ProdutoEntity;
import com.micro_erp_backend.startup.query.produto.ProdutoQuery;
import com.micro_erp_backend.startup.repository.IProdutoRepository;
import com.micro_erp_backend.startup.service.base.BaseService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ProdutoService extends BaseService<
        ProdutoDTO,
        ProdutoCommand,
        ProdutoEntity,
        IProdutoRepository,
        ProdutoQuery> {

    public ProdutoService(ProdutoQuery query, IProdutoRepository repository) {
        super(query, repository, ProdutoEntity.class);
    }
}
