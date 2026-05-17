package com.reconcilex.reconcilex.api.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Banco")
public class Banco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Banco;//
    private String nome;//
    private String pais;//
    private String codigo_Banco;//
    private LocalDateTime criado_em;
    public Long getId_Banco() {
        return id_Banco;
    }
    public void setId_Banco(Long idBanco) {
        this.id_Banco = idBanco;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public String getCodigo_Banco() {
        return codigo_Banco;
    }
    public void setCodigo_Banco(String codigo_Banco) {
        this.codigo_Banco = codigo_Banco;
    }
    public LocalDateTime getCriado_em() {
        return criado_em;
    }
    public void setCriado_em(LocalDateTime criado_em) {
        this.criado_em = criado_em;
    }
    
  
}
