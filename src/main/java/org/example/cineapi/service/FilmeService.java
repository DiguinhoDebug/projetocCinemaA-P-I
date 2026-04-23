package org.example.cineapi.service;


import org.example.cineapi.dto.FilmeRequestDTO;
import org.example.cineapi.dto.FilmeRespondeDTO;
import org.example.cineapi.model.Filme;
import org.example.cineapi.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {
    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository){
        this.repository = repository;
    }

//    public Filme salvar(Filme filme){
//        return repository.save(filme);
//    }

    public FilmeRespondeDTO buscarId(Long idFilme){
        Filme filme = repository.findById(idFilme).orElseThrow(() -> new RuntimeException("Filme não encontrado!"));
        return toRespondeDTO(filme);
    }

    public void deletar(Long idFilme){
        Filme filme = repository.findById(idFilme).orElseThrow(() -> new RuntimeException("Filme não encontrado!"));
        repository.delete(filme);
    }

    public FilmeRespondeDTO salvar(FilmeRequestDTO dto){
        Filme filme = toEntity(dto);
        Filme salvo = repository.save(filme);
        return toRespondeDTO(salvo);
    }

    public List<FilmeRespondeDTO> listar(){
        return repository.findAll().stream().map(this::toRespondeDTO).toList();
    }

    public FilmeRespondeDTO atualizar(Long idFilme, FilmeRequestDTO dto){
        Filme existente = repository.findById(idFilme).orElseThrow(() -> new RuntimeException("Filme não encontrado!"));
        existente.setTitulo(dto.titulo());
        existente.setGenero(dto.genero());
        existente.setDiretor(dto.diretor());
        existente.setAno(dto.ano());
        existente.setDuracao(dto.duracao());
        existente.setNota(dto.nota());

        Filme atualizado = repository.save(existente);
        return toRespondeDTO(atualizado);
    }
    //atualizar, buscar por titulo, deletar, etc.....

    private Filme toEntity(FilmeRequestDTO dto){
        Filme filme = new Filme();
        filme.setTitulo(dto.titulo());
        filme.setGenero(dto.genero());
        filme.setDiretor(dto.diretor());
        filme.setAno(dto.ano());
        filme.setDuracao(dto.duracao());
        filme.setNota(dto.nota());
        return filme;
    }

    private FilmeRespondeDTO toRespondeDTO(Filme filme){//pq é um filme que tá pronto (GET, etcc)
        return new FilmeRespondeDTO(
                filme.getIdFilme(),
                filme.getTitulo(),
                filme.getDiretor(),
                filme.getNota());


    }
}
