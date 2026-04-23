package org.example.cineapi.controller;


import jakarta.validation.Valid;
import org.example.cineapi.dto.FilmeRequestDTO;
import org.example.cineapi.dto.FilmeRespondeDTO;
import org.example.cineapi.model.Filme;
import org.example.cineapi.service.FilmeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {
    private final FilmeService service;
    public FilmeController(FilmeService service){
        this.service = service;
    }

    @GetMapping
    public List<FilmeRespondeDTO> listar(){
        return service.listar();
    }

    @PostMapping
    public FilmeRespondeDTO salvar(@RequestBody @Valid FilmeRequestDTO dto){
        return service.salvar(dto);
    }

    @PutMapping("/{idFilme}")
    public FilmeRespondeDTO atualizar(@PathVariable Long idFilme, @RequestBody @Valid FilmeRequestDTO dto){
        return service.atualizar(idFilme, dto);
    }

    @GetMapping("/{idFilme}")
    public FilmeRespondeDTO buscarPorId(@PathVariable Long idFilme){
        return service.buscarId(idFilme);
    }

    @DeleteMapping("/{idFilme}")
    public void deletar(@PathVariable Long idFilme){
        service.deletar(idFilme);
    }
}
