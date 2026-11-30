package com.example.oficinasabatina.controller;

import com.example.oficinasabatina.entity.OficinaSabatina;
import com.example.oficinasabatina.repository.OficinaSabatinaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
public class OficinaSabatinaController {

    private final OficinaSabatinaRepository repository;

    public OficinaSabatinaController(OficinaSabatinaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<OficinaSabatina>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OficinaSabatina> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(buscarOuFalhar(id));
    }

    @PostMapping
    public ResponseEntity<OficinaSabatina> criar(@Valid @RequestBody OficinaSabatina oficina) {
        oficina.setId(null);
        oficina.setTotalInscritos(0);
        oficina.setLotada(false);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(oficina));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OficinaSabatina> atualizar(@PathVariable Long id,
                                                     @Valid @RequestBody OficinaSabatina dados) {
        OficinaSabatina oficina = buscarOuFalhar(id);

        if (dados.getVagasMaximas() < oficina.getTotalInscritos()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "As vagas máximas não podem ser menores que o total de inscritos ("
                            + oficina.getTotalInscritos() + ")");
        }

        oficina.setNomeOficina(dados.getNomeOficina());
        oficina.setTutor(dados.getTutor());
        oficina.setSala(dados.getSala());
        oficina.setVagasMaximas(dados.getVagasMaximas());
        oficina.setLotada(oficina.getTotalInscritos() >= oficina.getVagasMaximas());

        return ResponseEntity.ok(repository.save(oficina));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        buscarOuFalhar(id);
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Regra de negócio: incrementa a inscrição e fecha a turma ao lotar
    @PostMapping("/{id}/inscrever")
    @Transactional
    public ResponseEntity<OficinaSabatina> inscrever(@PathVariable Long id) {
        OficinaSabatina oficina = buscarOuFalhar(id);

        if (Boolean.TRUE.equals(oficina.getLotada())
                || oficina.getTotalInscritos() >= oficina.getVagasMaximas()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Não há vagas restantes para esta oficina!");
        }

        oficina.setTotalInscritos(oficina.getTotalInscritos() + 1);

        if (oficina.getTotalInscritos().equals(oficina.getVagasMaximas())) {
            oficina.setLotada(true);
        }

        return ResponseEntity.ok(repository.save(oficina));
    }

    private OficinaSabatina buscarOuFalhar(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Oficina não encontrada: " + id));
    }
}
