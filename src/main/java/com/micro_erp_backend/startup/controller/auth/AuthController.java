package com.micro_erp_backend.startup.controller.auth;

import com.micro_erp_backend.startup.config.JwtConfig;
import com.micro_erp_backend.startup.model.auth.AuthCommand;
import com.micro_erp_backend.startup.model.auth.AuthResponseDTO;
import com.micro_erp_backend.startup.model.usuario.UsuarioEntity;
import com.micro_erp_backend.startup.service.usuario.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtConfig jwtConfig;

    public AuthController(
            UsuarioService usuarioService,
            JwtConfig jwtConfig,
            AuthenticationManager authenticationManager) {
        this.usuarioService = usuarioService;
        this.jwtConfig = jwtConfig;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping
    public ResponseEntity<?> createJwt(@RequestBody AuthCommand command) {

        try {

            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(command.getEmail(), command.getSenha())
            );

            UsuarioEntity userDetails = (UsuarioEntity) auth.getPrincipal();

            String token = jwtConfig.generateToken(userDetails);

            return ResponseEntity.ok(new AuthResponseDTO(userDetails,token));

        } catch (BadCredentialsException e) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");

        }


    }

}
