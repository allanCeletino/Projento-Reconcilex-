import java.time.LocalDateTime;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class RecebimentoIndutrial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRecebimnto;
    private String codigoReferencia;
    private Long valorRecebido;
    private LocalDateTime dataRecebimento;
    private String observacao;
    private LocalDateTime criadoEm;

    @ManyToOne
    @JoinColumn(name="idEmpresa")
    private Empresa empresa;

    
}
