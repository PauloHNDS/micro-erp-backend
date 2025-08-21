package com.micro_erp_backend.startup.controller.produto;

import com.micro_erp_backend.startup.controller.base.BaseController;
import com.micro_erp_backend.startup.model.produto.ProdutoCommand;
import com.micro_erp_backend.startup.model.produto.ProdutoDTO;
import com.micro_erp_backend.startup.model.produto.ProdutoEntity;
import com.micro_erp_backend.startup.query.produto.ProdutoQuery;
import com.micro_erp_backend.startup.repository.IProdutoRepository;
import com.micro_erp_backend.startup.service.produto.ProdutoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Produto", description = "Endpoints para gerenciamento de produtos")
@RestController
@RequestMapping("/produto")
public class ProdutoController extends BaseController<
        ProdutoDTO,
        ProdutoCommand,
        ProdutoEntity,
        IProdutoRepository,
        ProdutoQuery,
        ProdutoService> {
    public ProdutoController(ProdutoQuery query, ProdutoService service) {
        super(query, service);
    }

    @GetMapping("/teste-swagger")
    public String testeSwagger() {
        return "ok";
    }
}
