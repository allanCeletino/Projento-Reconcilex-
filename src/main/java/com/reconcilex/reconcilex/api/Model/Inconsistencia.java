package com.reconcilex.reconcilex.api.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.reconcilex.reconcilex.api.Enum.Niver_Risco;
import com.reconcilex.reconcilex.api.Enum.Tipo_Erro;
import com.reconcilex.reconcilex.api.Enum.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
/*codigo/
descricao/
tipo/
nivel_risco/
status/
valor_esperado
valor_encontrado
data_detectada
resolvido_em
empresa_id
transferencia_id
recebimento_id
usuario_id */

@Entity
@Table(name="Status_Tranfrencia")
public class Inconsistencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Inconsitencia;
    @Enumerated(EnumType.STRING)
    private Tipo_Erro tipo_Erro;
    private String decricao;
    @Enumerated(EnumType.STRING)
    private Niver_Risco niver_Risco;
    private Long codigo;
    @Enumerated(EnumType.STRING)
    private Status status;
    private BigDecimal valor_Eprado;
    private BigDecimal volor_Escontrado;
    private Boolean resolvido;

    private LocalDateTime dataDetectada;

    @ManyToOne
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    @ManyToOne
    @JoinColumn(name = "transferencia_id")
    private Transeferencia_Bancaria transferencia;

    @ManyToOne
    @JoinColumn(name = "id_")
    private Usuario usuario;

    public Long getId_Inconsitencia() {
        return id_Inconsitencia;
    }

    public void setId_Inconsitencia(Long id_Inconsitencia) {
        this.id_Inconsitencia = id_Inconsitencia;
    }

    public Tipo_Erro getTipo_Erro() {
        return tipo_Erro;
    }

    public void setTipo_Erro(Tipo_Erro tipo_Erro) {
        this.tipo_Erro = tipo_Erro;
    }

    public String getDecricao() {
        return decricao;
    }

    public void setDecricao(String decricao) {
        this.decricao = decricao;
    }

    public Niver_Risco getNiver_Risco() {
        return niver_Risco;
    }

    public void setNiver_Risco(Niver_Risco niver_Risco) {
        this.niver_Risco = niver_Risco;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public BigDecimal getValor_Eprado() {
        return valor_Eprado;
    }

    public void setValor_Eprado(BigDecimal valor_Eprado) {
        this.valor_Eprado = valor_Eprado;
    }

    public BigDecimal getVolor_Escontrado() {
        return volor_Escontrado;
    }

    public void setVolor_Escontrado(BigDecimal volor_Escontrado) {
        this.volor_Escontrado = volor_Escontrado;
    }

    public Boolean getResolvido() {
        return resolvido;
    }

    public void setResolvido(Boolean resolvido) {
        this.resolvido = resolvido;
    }

    public LocalDateTime getDataDetectada() {
        return dataDetectada;
    }

    public void setDataDetectada(LocalDateTime dataDetectada) {
        this.dataDetectada = dataDetectada;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Transeferencia_Bancaria getTransferencia() {
        return transferencia;
    }

    public void setTransferencia(Transeferencia_Bancaria transferencia) {
        this.transferencia = transferencia;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    

    
}
