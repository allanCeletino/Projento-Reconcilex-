package Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Model.Empresa;
import com.reconcilex.reconcilex.api.Repository.EmpresaRepository;
import com.reconcilex.reconcilex.api.Enum.Status;

import java.util.List;

import jakarta.transaction.Transactional;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    // 1. Busca por ID (Retorna a lista conforme seu Repository)
   
    public Empresa buscarIdEmpresa(Long id_Empresa){
        return empresaRepository.findById_Empresa(id_Empresa)
         .orElseThrow(() -> new RuntimeException("Empresa com Id " + id_Empresa + " não encontrado."));
    }
    @Transactional
    // 2. Salvar (Corrigido de salver para salvar)
    public Empresa salvar(Empresa empresa){
        return empresaRepository.save(empresa);
    }

    // 3. Buscar por CNPJ
    public List<Empresa> buscarCnpj(String cnpj){
        return empresaRepository.finByCnpjContainingIgnoreCase(cnpj);
    }

    // 4. Buscar por Nome
    public List<Empresa> buscarnome(String nome){
        return empresaRepository.finByNomeContainingIgnoreCase(nome);
    }

    // 5. Buscar por Status
    public List<Empresa> buscarStatus(Status status){
        return empresaRepository.findByStatus(status);
    }

    @Transactional
    // 6. Deletar (Corrigido para pegar a empresa correta da lista)
    public void deletar(Long id_Empresa) {
        // Busca a lista de empresas pelo ID
        Empresa empresa = buscarIdEmpresa(id_Empresa);
        empresaRepository.delete(empresa);
    }
}