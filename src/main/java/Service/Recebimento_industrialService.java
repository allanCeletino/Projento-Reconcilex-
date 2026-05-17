package Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Model.Recebimento_Industrial;
import com.reconcilex.reconcilex.api.Repository.Recebimento_industrialRepository;

import jakarta.transaction.Transactional;

@Service
public class Recebimento_industrialService {

    @Autowired
    private Recebimento_industrialRepository recebimento_industrialRepository;

   @Transactional
    public Recebimento_Industrial salvar(Recebimento_Industrial recebimento_Industrial) {
        return recebimento_industrialRepository.save(recebimento_Industrial);
    }

    public Recebimento_Industrial buscarPorIdRecebimento_Industrials(Long id_Recebimento){
        return recebimento_industrialRepository.findById(id_Recebimento)
         .orElseThrow(() -> new RuntimeException("Recebimento da industrial com o id " + id_Recebimento + " não encontrado."));
    }

  public List<Recebimento_Industrial> buscaPorValorRecebimento(BigDecimal valor_Recebindo) {
    // 1. Busca a lista no seu repositório
    List<Recebimento_Industrial> recebimentos = recebimento_industrialRepository.findByValor_Recebindo(valor_Recebindo);
    
    // 2. A sua validação inteligente para não devolver uma lista vazia sem aviso
    if (recebimentos.isEmpty()) {
        throw new RuntimeException("Nenhum recebimento industrial encontrado com o valor: " + valor_Recebindo);
    }
    
    // 3. Devolve a lista preenchida
    return recebimentos;
   }

    public Recebimento_Industrial buscarPorId(Long id_Recebimento) {
        return recebimento_industrialRepository.findById(id_Recebimento)
        .orElseThrow(() -> new RuntimeException("Recebimento Industrial com ID " + id_Recebimento + " não encontrado."));
    }

    public List<Recebimento_Industrial> buscaPorCodigoReferencia(Long Codigo_Referecia) {
        List<Recebimento_Industrial> lista = recebimento_industrialRepository.findByCodigo_Referecia(Codigo_Referecia);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum recebimento encontrado com o código de referência: " + Codigo_Referecia);
        }
        return lista;
    }

    public List<Recebimento_Industrial> buscaPorData(LocalDateTime data_Recebimeto) {
        List<Recebimento_Industrial> lista = recebimento_industrialRepository.findByData_Recebimento(data_Recebimeto);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum recebimento encontrado na data: " + data_Recebimeto);
        }
        return lista;
    }
        
    public List<Recebimento_Industrial> buscaPorObservacao(String observacao) {
        List<Recebimento_Industrial> lista = recebimento_industrialRepository.findByObsevacaoContainingIgnoreCase(observacao);
        if (lista.isEmpty()) {
            throw new RuntimeException("Nenhum recebimento encontrado com a observação: " + observacao);
        }
        return lista;
    }   
    @Transactional
    public void delete(Long id_Recebimento){
        Recebimento_Industrial recebimento_Industrial = buscarPorId(id_Recebimento);
        recebimento_industrialRepository.delete(recebimento_Industrial);
    }

}
