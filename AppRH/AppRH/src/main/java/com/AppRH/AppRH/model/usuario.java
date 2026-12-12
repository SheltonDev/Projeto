package com.AppRH.AppRH.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;

@Entity
public class usuario {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @NotEmpty 
    private String nomeUsuario;

    @NotEmpty 
    private String senha;

    public String getNomeusuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
