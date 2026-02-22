package org.utad.spring2libros.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.utad.spring2libros.model.Libro;
import org.utad.spring2libros.model.Usuario;
import org.utad.spring2libros.repository.LibroRepository;
import org.utad.spring2libros.repository.UserRepository;

import java.util.List;
import java.util.Optional;


@Service
public class UsuarioService {

    //instanciamos usuario repository
    @Autowired
    private UserRepository userRepository;
    //libro apra accedes al estado del libro por ejemplo
    @Autowired
    private LibroRepository libroRepository;

    //listar usuarios
    public Usuario findById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Usuario no encontrado."));

    }

    //obtener todos
    public List<Usuario> findAll(){
        return userRepository.findAll();
    }

    public Usuario saveUser(Usuario usuario) {
        return userRepository.save(usuario);
    }

    //eliminar usuario
    public void deleteById(Long id) {
        Optional<Usuario> usuario = userRepository.findById(id);
        if(usuario.isPresent()){
        userRepository.deleteById(id);
        }
    }

    //prestar libro
    //primero comprobar si ese libro esta disponible o no
    public Usuario prestar(Long idUsuario, Long idLibro) {
        //buscamos el usuario
        Usuario usuario = userRepository.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        //ahora el id del libro
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new EntityNotFoundException("Libro no encontrado"));

        //comprobar si esta disponible
        if(libro.isEsPrestado()){
            throw new IllegalStateException("❌ El libro ya está prestado");

        }
        //sino lo esta lo marcamos como prestado
        libro.setEsPrestado(true);

        //se lo damos al usuraio
        // RELACIÓN (lado propietario)
        libro.setUsuario(usuario);

        // Opcional pero recomendable (lado inverso)
        usuario.getLibros().add(libro);
        // Guardar SOLO libro (es el dueño de la relación)
        libroRepository.save(libro);
        return usuario;





    }

    //devolver
    public Usuario devolver(Long idUsuario, Long idLibro) {
        //buscamos el usuario
        Usuario usuario = userRepository.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        //ahora el id del libro
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new EntityNotFoundException("Libro no encontrado"));

        //lo marcamos como devuelto y pasa a ser false
        libro.setEsPrestado(false);
        //se lo quitaamos al usuario
        // ROMPER RELACIÓN (lado propietario)
        libro.setUsuario(null);
        usuario.getLibros().remove(libro);
        libroRepository.save(libro);
        return usuario;

    }


}
