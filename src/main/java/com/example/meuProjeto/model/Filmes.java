package com.example.meuProjeto.model;

import jakarta.persistence.*;

@Entity
@Table(name = "filme")
public class Filmes {
    @Id
    @Column(name= "id")
    private String id;
    @Column(name= "nome")
    private String nome;
    @Column(name= "duracao")
    private int duracao;
    @Column(name= "genero")
    private String genero;
    @Column(name= "ano")
    private int ano;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Filmes{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", duracao=" + duracao +
                ", genero='" + genero + '\'' +
                ", ano=" + ano +
                '}';
    }
}
