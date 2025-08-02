package com.Permisos.PermisosUsuario.model;

import jakarta.persistence.*; // <-- Solo estas anotaciones son necesarias
import lombok.Data;

@Data
@Entity
@Table(name = "rol")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol") // Especifica el nombre real de la columna
    private Integer idRol;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    public Rol() {}

}
