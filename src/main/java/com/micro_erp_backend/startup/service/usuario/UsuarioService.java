package com.micro_erp_backend.startup.service.usuario;

import com.micro_erp_backend.startup.config.SenhaConfig;
import com.micro_erp_backend.startup.model.usuario.UsuarioCommand;
import com.micro_erp_backend.startup.model.usuario.UsuarioDTO;
import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import com.micro_erp_backend.startup.query.usuario.UsuarioQuery;
import com.micro_erp_backend.startup.repository.IUsuarioRepository;
import com.micro_erp_backend.startup.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService extends BaseService<
        UsuarioDTO,
        UsuarioCommand,
        UsuarioEntity,
        IUsuarioRepository,
        UsuarioQuery
        > {

    private final SenhaConfig senhaConfig;

    public UsuarioService(UsuarioQuery query, IUsuarioRepository repository, SenhaConfig senhaConfig) {
        super(query, repository, UsuarioEntity.class);
        this.senhaConfig = senhaConfig;
    }

    @Override
    public UsuarioDTO update(UsuarioCommand command) throws Exception {

        command.setNewSenha(senhaConfig.passwordEncoder().encode(command.getSenha()));

        return super.update(command);

    }

    @Override
    public UsuarioDTO create(UsuarioCommand command) throws Exception {

        command.setNewSenha(senhaConfig.passwordEncoder().encode(command.getSenha()));

        return super.create(command);

    }
}
