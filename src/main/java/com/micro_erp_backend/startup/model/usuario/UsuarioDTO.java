package com.micro_erp_backend.startup.model.usuario;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.model.role.RoleDTO;
import lombok.Getter;

import java.util.Set;
import java.util.stream.Collectors;

@Getter
public class UsuarioDTO extends BaseDTO {

    private final String nome;

    private final String email;

    private final String telefone;

    private Set<RoleDTO> roles;

    public UsuarioDTO(UsuarioEntity usuarioEntity) {

        super(usuarioEntity);

        this.nome = usuarioEntity.getNome();

        this.email = usuarioEntity.getEmail();

        this.telefone = usuarioEntity.getTelefone();

        //this.roles = roles.stream().map(RoleDTO::new).collect(Collectors.toSet());

    }
}
