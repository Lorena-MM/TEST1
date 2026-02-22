package org.utad.spring2libros.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLibro;
    private Double precio;
    private String titulo;
    private String autor;
    private boolean esPrestado;

    //relaciones, el libro solo puede pertenecer a un usuario
    @ManyToOne
    //falta el join y la fk se pone asi por lenaguaje sql y poner la _
    @JoinColumn(name="id_usuario")
    @JsonBackReference
    private Usuario usuario;

}
