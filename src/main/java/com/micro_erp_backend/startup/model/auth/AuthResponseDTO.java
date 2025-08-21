package com.micro_erp_backend.startup.model.auth;

import com.micro_erp_backend.startup.model.role.RoleEntity;
import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import lombok.Getter;

import java.util.Set;
import java.util.stream.Collectors;

@Getter
public class AuthResponseDTO {

    private final String code;

    private final String nome;

    private final String email;

    private final String telefone;

    private final String token;

    private final Set<String> roles;

    public AuthResponseDTO(String code, String nome, String email, String telefone, String token, Set<String> roles) {
        this.code = code;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.token = token;
        this.roles = roles;
    }

    public AuthResponseDTO(UsuarioEntity usuarioEntity, String token) {
        this.code = String.valueOf(usuarioEntity.getCode());
        this.nome = usuarioEntity.getNome();
        this.email = usuarioEntity.getEmail();
        this.telefone = usuarioEntity.getTelefone();
        this.token = token;
        this.roles = usuarioEntity.getRoles().stream().map(RoleEntity::getNome).map(Enum::toString).collect(Collectors.toSet());
    }
}
