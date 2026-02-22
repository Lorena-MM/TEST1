package org.utad.spring2libros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.utad.spring2libros.model.Libro;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro,Long> {

    //crud basico le tenemos


    //obtener precio mayor que
     List<Libro> findByPrecioGreaterThan(Double price);

     //precio mayor que
    List<Libro> findByPrecioLessThan(Double price);

    //precio entre 2
    List<Libro> findByPrecioBetween(Double price1, Double price2);

    //ver si esta prestado o no, se hace busqueda al tenerlo como atributo en la entidad

}
