package com.example.meuProjeto.controller;

import com.example.meuProjeto.model.Filmes;
import com.example.meuProjeto.repository.FilmesRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private FilmesRepository filmesRepository;

    public FilmeController(FilmesRepository filmesRepository) {
        this.filmesRepository = filmesRepository;
    }

    @GetMapping("/{id}")
    public Filmes obterPorId(@PathVariable("id") String id) {
        return filmesRepository.findById(id).orElse(null);
    }

    @PostMapping
    public void salvar(@RequestBody Filmes filmes) {

        String id = UUID.randomUUID().toString();
        filmes.setId(id);
        filmesRepository.save(filmes);

        System.out.println("Filmes cadastrados: " + filmes);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id") String id) {
        filmesRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable("id") String id, @RequestBody Filmes filmes) {
        filmes.setId(id);
        filmesRepository.save(filmes);
    }

    @GetMapping
    public List<Filmes> buscar(@RequestParam("nome") String nome){
        return filmesRepository.findByNome(nome);
    }
}
