package com.reconcilex.reconcilex.api.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.reconcilex.reconcilex.api.Enum.Status_Tranfrencia;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Transeferencia_Bancaria")
public class Transeferencia_Bancaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_transeferencia;
    private String codigo_Traferencia;
    private BigDecimal valor;
    private LocalDateTime data_Transferecia;
    private String descricao;
    private LocalDateTime criado_em;
    @Enumerated(EnumType.STRING)
    private Status_Tranfrencia status_Tranfrencia;

  @ManyToOne
    @JoinColumn(name="id_Banco")
    private Banco banco;

   @ManyToOne
    @JoinColumn(name="id_EMpresa")
    private Empresa empresa;

    public Long getId_transeferencia() {
        return id_transeferencia;
    }

    public void setId_transeferencia(Long id_transeferencia) {
        this.id_transeferencia = id_transeferencia;
    }

    public String getCodigo_Traferencia() {
        return codigo_Traferencia;
    }

    public void setCodigo_Traferencia(String codigo_Traferencia) {
        this.codigo_Traferencia = codigo_Traferencia;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getData_Transferecia() {
        return data_Transferecia;
    }

    public void setData_Transferecia(LocalDateTime data_Transferecia) {
        this.data_Transferecia = data_Transferecia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getCriado_em() {
        return criado_em;
    }

    public void setCriado_em(LocalDateTime criado_em) {
        this.criado_em = criado_em;
    }

    public Status_Tranfrencia getStatus_Tranfrencia() {
        return status_Tranfrencia;
    }

    public void setStatus_Tranfrencia(Status_Tranfrencia status_Tranfrencia) {
        this.status_Tranfrencia = status_Tranfrencia;
    }

    public Banco getBanco() {
        return banco;
    }

    public void setBanco(Banco banco) {
        this.banco = banco;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    

    
}
