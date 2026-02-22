package org.utad.spring2libros.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Service;
import org.utad.spring2libros.model.Libro;
import org.utad.spring2libros.repository.LibroRepository;

import java.util.List;
import java.util.Optional;


@Service
public class LibroService {
    //instanciamos el repositorio
    @Autowired
    private LibroRepository libroRepository;

    //buscar pod id
    public Libro findById(Long id){
        return libroRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Libro no encontrado"));
    }

    //guardar libro
    public Libro save(Libro libro){
        return libroRepository.save(libro);
    }

    //listar todos los libros
    public List<Libro> findAll(){
        return libroRepository.findAll();
    }


    //eliminar libro
    public void  deletebyId(Long id){
        Optional<Libro> libro = libroRepository.findById(id);
        if(libro.isPresent()){
            libroRepository.delete(libro.get());
        }
    }

    //actualiza libro
    public Libro update(Long id,Libro libro){
    //comprobamos si existe
        //comprobar si existe
        Libro libroActual =libroRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Id no encontrado"));
        //le asignamos los datos
        libroActual.setTitulo(libro.getTitulo());
        libroActual.setPrecio(libro.getPrecio());
        libroActual.setAutor(libro.getAutor());
        //lo guardamos
        return libroRepository.save(libroActual);
    }

    //precio mayor a algo
    public List<Libro> mayorQue(Double price){
        return libroRepository.findByPrecioGreaterThan(price);
    }

    // menor a algo
    public List<Libro> menorque(Double price) {
        return libroRepository.findByPrecioLessThan(price);
    }

    //ver si esta disponible
    public boolean estaPrestado(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Libro no encontrado"));
        return libro.isEsPrestado();
    }

    public Optional<Libro> findByIdOptional(Long id) {
        return libroRepository.findById(id);
    }
}



