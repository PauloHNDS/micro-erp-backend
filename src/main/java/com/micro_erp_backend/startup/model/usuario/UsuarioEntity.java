package com.micro_erp_backend.startup.model.usuario;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.model.role.RoleEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.management.relation.Role;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Entity
@Table(name = "usuario")
public class UsuarioEntity extends BaseEntity<UsuarioCommand> implements UserDetails {

    @Column(name = "nome",length = 100)
    private String nome;

    @Column(name = "email",length = 100)
    private String email;

    @Column(name = "telefone",length = 20)
    private String telefone;

    @Column(name = "senha",length = 100)
    private String senha;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "usuario_role",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<RoleEntity> roles;

    public UsuarioEntity() {}

    public UsuarioEntity(BaseCommand baseCommand) {
        super(baseCommand);
    }

    public UsuarioEntity(UsuarioCommand usuarioCommand) {
        super(usuarioCommand);

        this.nome = usuarioCommand.getNome();
        this.email = usuarioCommand.getEmail();
        this.telefone = usuarioCommand.getTelefone();
        this.senha = usuarioCommand.getSenha();
        this.roles = usuarioCommand.getRole().stream().map(RoleEntity::new).collect(Collectors.toSet());

    }

    @Override
    public void update(UsuarioCommand usuarioCommand) {
        this.nome = usuarioCommand.getNome();
        this.email = usuarioCommand.getEmail();
        this.telefone = usuarioCommand.getTelefone();
        this.senha = usuarioCommand.getSenha();
        this.roles = usuarioCommand.getRole().stream().map(RoleEntity::new).collect(Collectors.toSet());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles.stream().map(r -> new SimpleGrantedAuthority(r.getNome().toString())).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return this.senha;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return this.apagado;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.apagado;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return this.apagado;
    }

    @Override
    public boolean isEnabled() {
        return this.apagado;
    }
}
