package com.reconcilex.reconcilex.api.Model;
import java.time.LocalDateTime;

import com.reconcilex.reconcilex.api.Enum.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Empresa")
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Empresa;
    private String nome;
    private String cnpj;
    private String setor;
    @Enumerated(EnumType.STRING)
    private Status status;
    private LocalDateTime criado_em;
    public Long getId_Empresa() {
        return id_Empresa;
    }
    public void setId_Empresa(Long id_Empresa) {
        this.id_Empresa = id_Empresa;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getSetor() {
        return setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public LocalDateTime getCriado_em() {
        return criado_em;
    }
    public void setCriado_em(LocalDateTime criado_em) {
        this.criado_em = criado_em;
    }

    

}
