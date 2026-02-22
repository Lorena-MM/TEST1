package org.utad.spring2libros.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.utad.spring2libros.model.Usuario;

@Repository
public interface UserRepository extends JpaRepository<Usuario,Long> {

//crud basico le tenemos
     Usuario findByNombre(String username);
     Usuario findByEmail(String email);


}
