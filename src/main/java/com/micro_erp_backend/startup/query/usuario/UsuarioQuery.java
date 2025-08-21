package com.micro_erp_backend.startup.query.usuario;

import com.micro_erp_backend.startup.config.SenhaConfig;
import com.micro_erp_backend.startup.model.usuario.UsuarioDTO;
import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import com.micro_erp_backend.startup.repository.IUsuarioRepository;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UsuarioQuery extends BaseQuery<UsuarioDTO, UsuarioEntity, IUsuarioRepository> implements UserDetailsService {

    private final SenhaConfig senhaConfig;

    public UsuarioQuery(IUsuarioRepository repository, EntityManager entityManager, SenhaConfig senhaConfig) {

        super(repository, entityManager, UsuarioDTO.class, UsuarioEntity.class);

        this.senhaConfig = senhaConfig;

    }


    @Override
    public UsuarioEntity loadUserByUsername(String username) throws UsernameNotFoundException {

        String sql = "select u from UsuarioEntity u where u.email = :username";

        TypedQuery<UsuarioEntity> query = entityManager.createQuery(sql, UsuarioEntity.class);

        query.setParameter("username", username);

        List<UsuarioEntity> usuarios = query.getResultList();

        return usuarios.getFirst();
    }

    public UsuarioEntity buscarUsuarioPeloEmailEhSenha(
            String email,String senha
    ) {

        String sql = "select u from UsuarioEntity u where u.email = :username and u.senha = :senha";

        TypedQuery<UsuarioEntity> query = entityManager.createQuery(sql, UsuarioEntity.class);

        query.setParameter("email", email);

        query.setParameter("senha",senhaConfig.passwordEncoder().encode(senha));


        List<UsuarioEntity> usuarios = query.getResultList();

        return usuarios.getFirst();
    }
}
