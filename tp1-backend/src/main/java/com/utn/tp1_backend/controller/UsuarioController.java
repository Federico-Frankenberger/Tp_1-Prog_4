package com.utn.tp1_backend.controller;

import com.utn.tp1_backend.dto.LoginResponse;
import com.utn.tp1_backend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tp")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/lista.php")
    public Object manejarLista(
            @RequestParam String action,
            @RequestParam(required = false) String usuario,
            @RequestParam(required = false) Long idUser,
            @RequestParam(required = false) String estado) {

        switch (action.toUpperCase()) {
            case "BUSCAR":
                // Si viene el parámetro 'usuario', filtramos; si no, traemos todos
                if (usuario != null && !usuario.isEmpty()) {
                    return usuarioService.buscarPorUsuario(usuario);
                }
                return usuarioService.listarTodos();

            case "BLOQUEAR":
                // Maneja tanto bloquear (Y) como desbloquear (N)
                String resultado = usuarioService.cambiarEstadoBloqueo(idUser, estado);
                if (resultado.equals("OK")) {
                    return new LoginResponse("OK", "Bloqueo Exitoso");
                } else {
                    return new LoginResponse("ERROR", resultado);
                }

            default:
                return new LoginResponse("ERROR", "Acción no reconocida");
        }
    }
}