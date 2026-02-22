package org.utad.spring2libros.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUser;
    private String nombre;
    private String email;
    private String password;

    //relaciones, el usuario puede tener varios libros , inicializar la lista siempre para evitar nullpointer
    @OneToMany(mappedBy = "usuario")
    @JsonManagedReference
    private List<Libro> libros = new ArrayList<>();

}
