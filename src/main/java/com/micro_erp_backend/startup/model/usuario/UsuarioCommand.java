package com.micro_erp_backend.startup.model.usuario;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.role.RoleCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioCommand extends BaseCommand {

    private String nome;

    private String email;

    private String telefone;

    private String senha;

    private Set<RoleCommand> role;

    public void setNewSenha(String senha) {
        this.senha = senha;
    }

}
