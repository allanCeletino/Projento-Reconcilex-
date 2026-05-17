package com.reconcilex.reconcilex.api.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Enum.Cargo;
import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Model.Usuario;



@Repository
public interface  UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByStatus(Status status);
    List<Usuario> findByNome(String nome);
    List<Usuario> findByCargo(Cargo cargo);
    Optional<Usuario> findByIdUsuario(Long id_Usuario);
}
