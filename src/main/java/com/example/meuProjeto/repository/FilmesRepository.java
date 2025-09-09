package com.example.meuProjeto.repository;

import com.example.meuProjeto.model.Filmes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmesRepository extends JpaRepository<Filmes, String> {
    List<Filmes> findByNome(String nome);
}
