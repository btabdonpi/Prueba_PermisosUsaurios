package com.Permisos.PermisosUsuario.service;

import com.Permisos.PermisosUsuario.dto.UsuarioDTO;
import com.Permisos.PermisosUsuario.model.Rol;

import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> obtenerUsuariosActivos();
    List<Rol> obtenerRolesActivos();
    String activarUsuario(Integer id);
    String desactivarUsuario(Integer id);
    String asignarRol(Integer id, Integer idRol);
}
