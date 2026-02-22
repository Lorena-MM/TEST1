package org.utad.spring2libros.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.utad.spring2libros.model.Libro;
import org.utad.spring2libros.service.LibroService;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    //instanciamos el servicio
    LibroService libroService;
    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    //obtener libros por id
    @GetMapping("/{idLibro}")
    public Libro libroActual(@PathVariable Long idLibro) {
        return libroService.findById(idLibro);

    }

    //lsitar todos los libros
    @GetMapping
    public List<Libro> allBooks() {
        return libroService.findAll();
    }

    //crear un libro (poner Resposne Entity cuando se crea, actualiza o borra algo)
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(libroService.save(libro));
    }

    //eliminar libro
    @DeleteMapping("/{idBorrar}")
    public void  borrarLibro(@PathVariable Long idBorrar) {
        libroService.deletebyId(idBorrar);
    }

    //actualizar libro
    @PutMapping("/actualizar/{id}")
    public Libro updateLibro(@PathVariable Long id, @RequestBody Libro libroActual) {
        return libroService.update(id,libroActual);
    }


    //obtener libros por precio
    @GetMapping("/+price")
    public List<Libro> mayorQue( @RequestParam Double price) {
        return libroService.mayorQue(price);
    }


    //libros precio menor que 6
    @GetMapping("/-price")
    public List<Libro> menorQue( @RequestParam Double price) {
        return libroService.menorque(price);
    }

    /// saber si un libro está prestado
    @GetMapping("/prestado/{id}")
    public Boolean prestadoLibro(@PathVariable Long id) {
        return libroService.estaPrestado(id);




}}
