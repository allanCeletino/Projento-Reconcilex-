package Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.reconcilex.reconcilex.api.Enum.Niver_Risco;
import com.reconcilex.reconcilex.api.Enum.Tipo_Erro;
import com.reconcilex.reconcilex.api.Model.Inconsistencia;
import com.reconcilex.reconcilex.api.Repository.InconsistenciaRepository;
// Importe seus Enums aqui também se necessário

@Service
public class InconsistenciaService {

    @Autowired
    private InconsistenciaRepository inconsistenciaRepository;

    // 1. SALVAR (Altera banco -> Tem @Transactional)
    @Transactional
    public Inconsistencia salvar(Inconsistencia inconsistencia) {
        return inconsistenciaRepository.save(inconsistencia);
    }

    // 2. DELETAR (Altera banco -> Tem @Transactional)
    @Transactional
    public void deletar(Long id) {
        Inconsistencia inconsistencia = buscarPorId(id);
        inconsistenciaRepository.delete(inconsistencia);
    }

    // 3. BUSCAR POR ID (Apenas leitura -> Sem @Transactional)
    public Inconsistencia buscarPorId(Long id) {
        return inconsistenciaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Inconsistência com ID " + id + " não encontrada."));
    }

    // 4. BUSCAR POR RESOLVIDO (true/false)
    public List<Inconsistencia> buscarPorResolvido(boolean resolvido) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByResolvido(resolvido);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada com o status de resolução informado.");
        }
        return lista;
    }

    // 5. BUSCAR POR NÍVEL DE RISCO
    public List<Inconsistencia> buscarPorNivelRisco(Niver_Risco nivel_Risco) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByNivelRisco(nivel_Risco);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada com o nível de risco: " + nivel_Risco);
        }
        return lista;
    }

    // 6. BUSCAR POR TIPO DE ERRO
    public List<Inconsistencia> buscarPorTipoErro(Tipo_Erro tipoErro) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByTipoErro(tipoErro);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada para o tipo de erro: " + tipoErro);
        }
        return lista;
    }

    // 7. BUSCAR POR VALOR ESPERADO
    public List<Inconsistencia> buscarPorValorEsperado(BigDecimal valor_Esprado) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByValor_Esprado(valor_Esprado);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada com o valor esperado de: " + valor_Esprado);
        }
        return lista;
    }

    // 8. BUSCAR POR VALOR ENCONTRADO
    public List<Inconsistencia> buscarPorValorEncontrado(BigDecimal valor_Escontrado) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByValor_Escontrado(valor_Escontrado);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada com o valor encontrado de: " + valor_Escontrado);
        }
        return lista;
    }

    // 9. BUSCAR POR DESCRIÇÃO (Palavra-chave)
    public List<Inconsistencia> buscarPorDescricao(String descricao) {
        List<Inconsistencia> lista = inconsistenciaRepository.findByDescricaoContainingIgnoreCase(descricao);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhuma inconsistência encontrada com o termo: " + descricao);
        }
        return lista;
    }
}