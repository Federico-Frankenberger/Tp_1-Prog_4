package com.utn.tp1_backend.service;

import com.utn.tp1_backend.dto.LoginResponse;
import com.utn.tp1_backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UsuarioRepository repository;

    public LoginResponse validarLogin(String user, String pass) {
        return repository.findByUsuarioAndClave(user, pass)
                .map(u -> new LoginResponse("OK", "Ingreso Valido. Usuario " + u.getUsuario()))
            .orElse(new LoginResponse("ERROR", "Ingreso Invalido, usuario y/o clave incorrecta"));
    }
}