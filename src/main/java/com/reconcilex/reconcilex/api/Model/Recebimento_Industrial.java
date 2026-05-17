package com.reconcilex.reconcilex.api.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Recebimento_Industrial")
public class Recebimento_Industrial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Recebimento;
    private Long codigo_Referencia;
    private BigDecimal valor_Recebido;
    private LocalDateTime data_Recebimeto;
    private String obsevacao;
    private LocalDateTime criado_em;
    @ManyToOne
    @JoinColumn(name="id_Empresa")
    private Empresa empresa;
    public Long getId_Recebimento() {
        return id_Recebimento;
    }
    public void setId_Recebimento(Long id_Recebimento) {
        this.id_Recebimento = id_Recebimento;
    }
    public Long getCodigo_Referencia() {
        return codigo_Referencia;
    }
    public void setCodigo_Referencia(Long codigo_Referencia) {
        this.codigo_Referencia = codigo_Referencia;
    }
    public BigDecimal getValor_Recebido() {
        return valor_Recebido;
    }
    public void setValor_Recebido(BigDecimal valor_Recebido) {
        this.valor_Recebido = valor_Recebido;
    }
    public LocalDateTime getData_Recebimeto() {
        return data_Recebimeto;
    }
    public void setData_Recebimeto(LocalDateTime data_Recebimeto) {
        this.data_Recebimeto = data_Recebimeto;
    }
    public String getObsevacao() {
        return obsevacao;
    }
    public void setObsevacao(String obsevacao) {
        this.obsevacao = obsevacao;
    }
    public LocalDateTime getCriado_em() {
        return criado_em;
    }
    public void setCriado_em(LocalDateTime criado_em) {
        this.criado_em = criado_em;
    }
    public Empresa getEmpresa() {
        return empresa;
    }
    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    
}
