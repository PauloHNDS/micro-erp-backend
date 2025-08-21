package com.micro_erp_backend.startup.controller.usuario;

import com.micro_erp_backend.startup.controller.base.BaseController;
import com.micro_erp_backend.startup.model.usuario.UsuarioCommand;
import com.micro_erp_backend.startup.model.usuario.UsuarioDTO;
import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import com.micro_erp_backend.startup.query.usuario.UsuarioQuery;
import com.micro_erp_backend.startup.repository.IUsuarioRepository;
import com.micro_erp_backend.startup.service.usuario.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Usuario", description = "Endpoints para gerenciamento dos usuarios")
@RestController
@RequestMapping("usuario")
public class UsuarioController extends BaseController<
        UsuarioDTO,
        UsuarioCommand,
        UsuarioEntity,
        IUsuarioRepository,
        UsuarioQuery,
        UsuarioService> {

    public UsuarioController(UsuarioQuery query, UsuarioService service) {
        super(query, service);
    }
}
