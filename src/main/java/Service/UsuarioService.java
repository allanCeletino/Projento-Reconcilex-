package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconcilex.reconcilex.api.Enum.Cargo;
import com.reconcilex.reconcilex.api.Enum.Status;
import com.reconcilex.reconcilex.api.Model.Usuario;
import com.reconcilex.reconcilex.api.Repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. Salvar (Corrigido para salvar)
    @Transactional
    public Usuario salvar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    // 2. Buscar por ID (Atualizado para o findById padrão do Spring, igual ao Banco e Empresa)
    public Usuario bucarPorIdUsuarios(Long id_Usuario){
        return usuarioRepository.findById(id_Usuario)
         .orElseThrow(() -> new RuntimeException("Usuario com esse id " + id_Usuario + " nao existe"));
    }

    // 3. Buscar por Nome
    public List<Usuario> bucarPorNome(String nome){
        return usuarioRepository.findByNome(nome);
    }

    // 4. Buscar por Cargo
    public List<Usuario> bucarPorCargo(Cargo cargo){
        return usuarioRepository.findByCargo(cargo);
    }

    // 5. Buscar por Status
    public List<Usuario> bucarPorStatus(Status status){
        return usuarioRepository.findByStatus(status);
    }
    @Transactional
    public void deleta(Long id_Usuario){
        Usuario usuario = bucarPorIdUsuarios(id_Usuario);
        usuarioRepository.delete(usuario);
    }
    
}
