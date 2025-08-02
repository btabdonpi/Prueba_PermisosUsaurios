package com.Permisos.PermisosUsuario.repository;

import com.Permisos.PermisosUsuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    List<Usuario> findByEstatusIdEstatus(Integer idEstatus);
}