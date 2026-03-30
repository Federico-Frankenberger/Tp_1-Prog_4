package com.utn.tp1_backend.controller;

import com.utn.tp1_backend.dto.LoginResponse;
import com.utn.tp1_backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tp")
@CrossOrigin(origins = "*") // Importante para conectar con el Frontend
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login.php")
    public LoginResponse login(@RequestParam String user, @RequestParam String pass) {
        return authService.validarLogin(user, pass);
    }
}
