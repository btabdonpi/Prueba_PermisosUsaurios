package com.Permisos.PermisosUsuario.service;

import com.Permisos.PermisosUsuario.dto.UsuarioDTO;
import com.Permisos.PermisosUsuario.model.Rol;
import com.Permisos.PermisosUsuario.model.Usuario;
import com.Permisos.PermisosUsuario.repository.EstatusRepository;
import com.Permisos.PermisosUsuario.repository.RolRepository;
import com.Permisos.PermisosUsuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private RolRepository rolRepo;

    @Autowired
    private EstatusRepository estatusRepo;

    private final Integer ID_ACTIVO = 1;
    private final Integer ID_INACTIVO = 2;
    private final Integer ID_ADMIN = 1;

    @Override
    public List<UsuarioDTO> obtenerUsuariosActivos() {
        return usuarioRepo.findByEstatusIdEstatus(ID_ACTIVO).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<Rol> obtenerRolesActivos() {
        return rolRepo.findAll();
    }

    @Override
    public String activarUsuario(Integer id) {
        Usuario u = usuarioRepo.findById(id).orElse(null);
        if (u == null) return "Usuario no encontrado.";
        if (u.getEstatus().getIdEstatus().equals(ID_ACTIVO)) return "El usuario ya está activo.";
        u.setEstatus(estatusRepo.findById(ID_ACTIVO).orElse(null));
        usuarioRepo.save(u);
        return "Usuario activado correctamente.";
    }

    @Override
    public String desactivarUsuario(Integer id) {
        Usuario u = usuarioRepo.findById(id).orElse(null);
        if (u == null) return "Usuario no encontrado.";
        if (u.getEstatus().getIdEstatus().equals(ID_INACTIVO)) return "El usuario ya está inactivo.";
        if (u.getRol().getIdRol().equals(ID_ADMIN)) return "No se puede desactivar al administrador.";
        u.setEstatus(estatusRepo.findById(ID_INACTIVO).orElse(null));
        usuarioRepo.save(u);
        return "Usuario desactivado correctamente.";
    }

    @Override
    public String asignarRol(Integer id, Integer idRol) {
        Usuario u = usuarioRepo.findById(id).orElse(null);
        Rol r = rolRepo.findById(idRol).orElse(null);
        if (u == null) return "Usuario no encontrado.";
        if (r == null) return "Rol no encontrado.";
        u.setRol(r);
        usuarioRepo.save(u);
        return "Rol asignado correctamente.";
    }

    private UsuarioDTO convertToDTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(u.getIdUsuario());
        dto.setNombre(u.getNombre());
        dto.setCorreo(u.getCorreo());
        dto.setRol(u.getRol().getNombre());
        dto.setEstatus(u.getEstatus().getNombre());
        return dto;
    }
}
