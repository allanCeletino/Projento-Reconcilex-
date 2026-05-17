package Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Model.Transeferencia_Bancaria;
import com.reconcilex.reconcilex.api.Repository.Transeferencia_BancariaRepository;

 import java.time.LocalDateTime;

@Service
public class TransefenciaService {

    @Autowired
    private Transeferencia_BancariaRepository transeferencia_BancariaRepository;

    public Transeferencia_Bancaria salver(Transeferencia_Bancaria transeferencia_Bancaria){
        return transeferencia_BancariaRepository.save(transeferencia_Bancaria);
    }
   
    public Transeferencia_Bancaria buscaPorIdTranseferencia_Bancaria(Long id_Transeferencia){
        return transeferencia_BancariaRepository.findById(id_Transeferencia)
         .orElseThrow(() -> new RuntimeException("A Transeferencia_Bancaria com esse Id "+ id_Transeferencia + " não encontrado"));
    }

    public List<Transeferencia_Bancaria> buscarPorStatus(Status status){
        return transeferencia_BancariaRepository.findByStatus(status);
    }
    public List<Transeferencia_Bancaria> buscarPorValor(BigDecimal valor){
        return transeferencia_BancariaRepository.findByValor(valor);
    }



    public List<Transeferencia_Bancaria> buscaPorDataTranseferencia_Bancarias(LocalDateTime Data_Transeferencia) {
    // 1. Busca a lista no repositório passando o LocalDateTime
    List<Transeferencia_Bancaria> transferencias = transeferencia_BancariaRepository.findByData_Transeferencia(Data_Transeferencia);
    
    // 2. A mesma validação inteligente que você adotou!
    if (transferencias.isEmpty()) {
        throw new RuntimeException("Nenhuma transferência bancária encontrada na data e hora: " + Data_Transeferencia);
    }
    return transferencias;
    }

    public List<Transeferencia_Bancaria> buscaPorCodigo_Transeferencia(Long Codigo_Transeferencia){
        return transeferencia_BancariaRepository.findByCodigo_Transeferencia(Codigo_Transeferencia);
    }

    public List<Transeferencia_Bancaria> buscaPorDescricao(String descricao){
        return transeferencia_BancariaRepository.findByDescricaoContainingIgnoreCase(descricao);
    }

}
