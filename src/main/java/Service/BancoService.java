package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Model.Banco;
import com.reconcilex.reconcilex.api.Repository.BancoRepository;

import jakarta.transaction.Transactional;

@Service//fala para o sistema que isso é um service aonde depois dos contolle e elle que fala com os Repository
public class BancoService {
    @Autowired 
    private BancoRepository bancoRepository;

    // 1. Salvar ou Atualizar um Banco
    @Transactional
    public Banco salvar(Banco banco) {
        return bancoRepository.save(banco);
    }

    public List<Banco> listarTodos(){
        return bancoRepository.findAll();
    }

    public Banco BuscarPorIDBanco(Long id_Banco){
        return bancoRepository.findByIdBanco(id_Banco)
         .orElseThrow(() -> new RuntimeException("Banco com ID " + id_Banco + " não encontrado."));
    }

   // 4. Buscar por Nome usando o seu método customizado
    public List<Banco> buscaPorNome(String nome) {
    List<Banco> bancos = bancoRepository.findByNomeContainingIgnoreCase(nome);
    
    // Se a lista estiver vazia, significa que nenhum banco foi encontrado
    if (bancos.isEmpty()) {
        throw new RuntimeException("Nenhum banco encontrado com o nome: " + nome);
    }
    
    return bancos;
    }

    public List<Banco> buscaPorPais(String pais){
        List<Banco> bancos = bancoRepository.findByPaisContainingIgnoreCase(pais);

        if(bancos.isEmpty()){
           throw new RuntimeException("Nenhum banco encontrado nesse pais: " + pais); 
        }
        return bancos;
    }
@Transactional
// Mudado de Deletir para deletar
    public void deletar(Long id_Banco){
    Banco banco = BuscarPorIDBanco(id_Banco);
    bancoRepository.delete(banco);
}

    
}
