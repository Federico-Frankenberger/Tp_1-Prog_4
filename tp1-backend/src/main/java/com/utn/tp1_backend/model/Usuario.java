package com.utn.tp1_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios_utn")
@Data // De Lombok
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String usuario;
    private String clave;
    private String apellido;
    private String nombre;
    private String bloqueado;
}