package com.reconcilex.reconcilex.api.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Model.Banco;
import com.reconcilex.reconcilex.api.Model.Log_Auditoria;

@Repository
public interface  Log_AuditoriaRepository extends JpaRepository<Log_Auditoria, Long> {

    List<Log_Auditoria> findByAcaoContainingIgnoreCase(String Acao);
    List<Log_Auditoria> findByDataAcao(LocalDateTime dataAcao);
    List<Log_Auditoria> findByEntidadeContainingIgnoreCase(String entidade);
    Optional<Log_Auditoria> findById_Log(Long id_Log);
}
