package com.reconcilex.reconcilex.api.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
//tudo certo

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconcilex.reconcilex.api.Model.Inconsistencia;
import com.reconcilex.reconcilex.api.Enum.Niver_Risco;
import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Enum.Tipo_Erro;




@Repository
public interface InconsistenciaRepository extends JpaRepository<Inconsistencia, Long> {

    List<Inconsistencia> findByResolvido(boolean resolvido);
    List<Inconsistencia> findByNivelRisco(Niver_Risco nivel_Risco);
    List<Inconsistencia> findByTipoErro(Tipo_Erro tipoErro);
    Optional<Inconsistencia> findById_Inconsistencias(Long Id_Inconsistencias);
    List<Inconsistencia> findByDescricaoContainingIgnoreCase(String Descricao);
    List<Inconsistencia> findByCodigo(Long codigo);
    List<Inconsistencia> findByStatus(Status status);
    List<Inconsistencia> findByValor_Esprado(BigDecimal Valor_Esprado);
    List<Inconsistencia> findByValor_Escontrado(BigDecimal Valor_Escontrado);

}