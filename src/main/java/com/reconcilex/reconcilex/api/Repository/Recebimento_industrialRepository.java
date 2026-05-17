package com.reconcilex.reconcilex.api.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Model.Recebimento_Industrial;




import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Garanta que esse import da sua Model exista:
import com.reconcilex.reconcilex.api.Model.Recebimento_Industrial; 

@Repository
public interface Recebimento_industrialRepository extends JpaRepository<Recebimento_Industrial, Long> {

    // CORRIGIDO: Mudado de Recebimento_industrialRepository para Recebimento_Industrial
    List<Recebimento_Industrial> findByCodigo_Referecia(Long Codigo_Referecia);
    
    // CORRIGIDO: Mudado de Recebimento_industrialRepository para Recebimento_Industrial
    List<Recebimento_Industrial> findByValor_Recebindo(BigDecimal valor_Recebindo);
    
    // CORRIGIDO: Mudado de Recebimento_industrialRepository para Recebimento_Industrial
    List<Recebimento_Industrial> findByData_Recebimento(LocalDateTime data_Recebimeto);
    
    // CORRIGIDO: Mudado de Recebimento_industrialRepository para Recebimento_Industrial
    List<Recebimento_Industrial> findByObsevacaoContainingIgnoreCase(String observacao);
    
    // CORRIGIDO: Mudado de Recebimento_industrialRepository para Recebimento_Industrial
    Optional<Recebimento_Industrial> findById_Recebimento(Long id_Recebimento);
  
}
