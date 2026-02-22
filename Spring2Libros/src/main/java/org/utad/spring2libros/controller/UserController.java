package org.utad.spring2libros.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.utad.spring2libros.model.Usuario;
import org.utad.spring2libros.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UserController {
    //intanciamos
    UsuarioService usuarioService;

    public UserController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    //listar usuarios
    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarioService.findAll();
    }

    //crear usuario
    @PostMapping
    public Usuario create(@RequestBody Usuario usuario) {
        return usuarioService.saveUser(usuario);
    }

    //eliminar usuario
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        usuarioService.deleteById(id);

    }

    //prestar libro

    @PutMapping("/prestar/{idUsuario}/{idLibro}")
    public ResponseEntity<String> prestarLibro(@PathVariable Long idUsuario, @PathVariable Long idLibro){
        usuarioService.prestar(idUsuario,idLibro);
        return ResponseEntity.ok("Libro prestado correctamente");
    }


    @PutMapping("/devolver/{idUsuario}/{idLibro}")
    public ResponseEntity<String> devolverLibro(@PathVariable Long idUsuario, @PathVariable Long idLibro){
        usuarioService.devolver(idUsuario,idLibro);
        return ResponseEntity.ok("Libro devuelto correctamente");
    }

}





