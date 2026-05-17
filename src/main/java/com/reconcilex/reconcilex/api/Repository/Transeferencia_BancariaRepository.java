package com.reconcilex.reconcilex.api.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Model.Transeferencia_Bancaria;


@Repository
public interface  Transeferencia_BancariaRepository extends JpaRepository<Transeferencia_Bancaria, Long> {

    List<Transeferencia_Bancaria> findByDescricaoContainingIgnoreCase(String descricao);
    List<Transeferencia_Bancaria> findByStatus(Status status); 
    List<Transeferencia_Bancaria> findByData_Transeferencia(LocalDateTime Data_Transeferencia);
    List<Transeferencia_Bancaria> findByValor(BigDecimal valor);
    List<Transeferencia_Bancaria> findByCodigo_Transeferencia(Long Codigo_Transeferencia);
    Optional<Transeferencia_Bancaria> findById_Transeferencia(Long id_Transeferencia);
}
