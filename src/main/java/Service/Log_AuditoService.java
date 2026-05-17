package Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Model.Log_Auditoria;
import com.reconcilex.reconcilex.api.Model.Recebimento_Industrial;
import com.reconcilex.reconcilex.api.Repository.Log_AuditoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.transaction.Transactional;

@Service
public class Log_AuditoService {
    @Autowired
    private Log_AuditoriaRepository log_AuditoriaRepository;
@Transactional
   public Log_Auditoria salvar(Log_Auditoria log_Auditoria) {
    // Corrigido para usar as variáveis com letras minúsculas corretamente
    return log_AuditoriaRepository.save(log_Auditoria);
   }

   public Log_Auditoria buscarPorId(Long  id_Log){
        return log_AuditoriaRepository.findById_Log( id_Log)
         .orElseThrow(() -> new RuntimeException("Log_Auditoria com Id " + id_Log + " não encontrado."));
   }

   public List<Log_Auditoria> buscarPoracao(String acao){
        return log_AuditoriaRepository.findByAcaoContainingIgnoreCase(acao);
   }

   public List<Log_Auditoria>  buscarPorEnidade(String entidade){
    return log_AuditoriaRepository.findByEntidadeContainingIgnoreCase(entidade);
   }

    public List<Log_Auditoria> buscaPorData(LocalDateTime dataAcao) {
    // 1. Corrigido o método do repositório para buscar dados de log, não de recebimento
    List<Log_Auditoria> lista = log_AuditoriaRepository.findByDataAcao(dataAcao);
    
    // 2. Corrigida a variável para dataAcao e o texto para Log de Auditoria
    if (lista.isEmpty()) {
        throw new RuntimeException("Nenhum log de auditoria encontrado na data: " + dataAcao);
    }
    //oi
    return lista;
}
   @Transactional // Perfeito! Mantém a segurança da alteração no banco
public void deletar(Long id_Log) {
    // Corrigido o nome da chamada do método para buscarPorId
    Log_Auditoria log_Auditoria = buscarPorId(id_Log);
    log_AuditoriaRepository.delete(log_Auditoria);
} 
}
