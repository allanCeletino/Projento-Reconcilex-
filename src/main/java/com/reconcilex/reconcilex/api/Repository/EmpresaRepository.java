package com.reconcilex.reconcilex.api.Repository;

//tudo certo

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Model.Banco;
import com.reconcilex.reconcilex.api.Model.Empresa;
import com.reconcilex.reconcilex.api.Model.Usuario;



@Repository
public interface  EmpresaRepository extends JpaRepository<Empresa, Long> {

    
    Optional<Empresa> findById_Empresa(Long id_Empresa);
    List<Empresa> finByNomeContainingIgnoreCase(String nome);
    List<Empresa> finByCnpjContainingIgnoreCase(String cnpj);
    List<Empresa> findByStatus(Status status);
 
}
