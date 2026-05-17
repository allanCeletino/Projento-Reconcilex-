package com.reconcilex.reconcilex.api.Repository;

//tudo sento

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Model.Banco;
import com.reconcilex.reconcilex.api.Model.Usuario;

@Repository
public interface  BancoRepository extends JpaRepository<Banco, Long> {

    Optional<Banco> findByIdBanco(Long id_Banco);
    List<Banco> findByNomeContainingIgnoreCase(String nome);
    List<Banco> findByPaisContainingIgnoreCase(String pais);
    List<Banco> findByCodigo_BancoContainingIgnoreCase(String Codigo_Banco);
    
}
