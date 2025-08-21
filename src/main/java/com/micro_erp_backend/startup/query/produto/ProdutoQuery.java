package com.micro_erp_backend.startup.query.produto;

import com.micro_erp_backend.startup.model.produto.ProdutoDTO;
import com.micro_erp_backend.startup.model.produto.ProdutoEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import com.micro_erp_backend.startup.repository.IProdutoRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;

@Service
public class ProdutoQuery extends BaseQuery<ProdutoDTO, ProdutoEntity, IProdutoRepository> {

    public ProdutoQuery(IProdutoRepository repository, EntityManager entityManager) {
        super(repository, entityManager, ProdutoDTO.class, ProdutoEntity.class);
    }

}
