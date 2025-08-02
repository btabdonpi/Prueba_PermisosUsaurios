package com.Permisos.PermisosUsuario.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "estatus")
public class Estatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estatus")
    private Integer idEstatus;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    public Estatus() {}


}