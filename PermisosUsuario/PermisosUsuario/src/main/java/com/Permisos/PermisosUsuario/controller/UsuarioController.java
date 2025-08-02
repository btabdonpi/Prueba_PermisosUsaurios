package com.Permisos.PermisosUsuario.controller;

import com.Permisos.PermisosUsuario.dto.UsuarioDTO;
import com.Permisos.PermisosUsuario.model.Rol;
import com.Permisos.PermisosUsuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//INTENTARE USAR JAVA DOC, PERO SI SOY SINCERO NO RECUERDO MUY BIEN COMO DOCUEMNTAR CORRECTAMENTE
//POR CUESTIONES DE TIEMPO HARE LAS ANOTACIONES DE MANERA AMBIGUA
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Obtiene todos los usuarios con estatus activo
     * Método: GET
     */
    @GetMapping("/activos")
    public ResponseEntity<List<UsuarioDTO>> obtenerUsuariosActivos() {
        List<UsuarioDTO> usuarios = usuarioService.obtenerUsuariosActivos();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * Obtiene todos los roles con estatus activo
     * Método: GET
     */
    @GetMapping("/roles/activos")
    public ResponseEntity<List<Rol>> obtenerRolesActivos() {
        List<Rol> roles = usuarioService.obtenerRolesActivos();
        return ResponseEntity.ok(roles);
    }

    /**
     * Activa un usuario (cambia su estatus a Activo)
     * Método: PUT
     */
    @PutMapping("/{id}/activar")
    public ResponseEntity<String> activarUsuario(@PathVariable Integer id) {
        String resultado = usuarioService.activarUsuario(id);
        return ResponseEntity.ok(resultado);
    }

    /**
     * Desactiva un usuario (cambia su estatus a Inactivo)
     * Método: PUT
     */
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<String> desactivarUsuario(@PathVariable Integer id) {
        String resultado = usuarioService.desactivarUsuario(id);
        return ResponseEntity.ok(resultado);
    }

    /**
     * Asigna un rol a un usuario específico
     * Método: PUT
     */
    @PutMapping("/{id}/rol")
    public ResponseEntity<String> asignarRol(
            @PathVariable Integer id,
            @RequestParam Integer idRol) {
        String resultado = usuarioService.asignarRol(id, idRol);
        return ResponseEntity.ok(resultado);
    }
}