import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.OneToMany;

@Entity
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmpresa;
    private String nome;
    private String cnpj;
    private String setor;
    private String status;
    private LocalDateTime criadoEm;
    
    @OneToMany(mappedBy = "empresa")
    private List<Empresa> empresa;
}