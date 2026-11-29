package br.com.etechoracio.oficinasabatina.controller;

import br.com.etechoracio.oficinasabatina.entity.OficinaSabatina;
import br.com.etechoracio.oficinasabatina.repository.OficinaSabatinaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public List<OficinaSabatina> listarTodas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OficinaSabatina> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OficinaSabatina> criar(@RequestBody OficinaSabatina oficina) {
        oficina.setId(null);
        oficina.setTotalInscritos(0);
        oficina.setLotada(false);
        OficinaSabatina salva = repository.save(oficina);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OficinaSabatina> atualizar(@PathVariable Long id, @RequestBody OficinaSabatina dados) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNomeOficina(dados.getNomeOficina());
                    existente.setTutor(dados.getTutor());
                    existente.setSala(dados.getSala());
                    existente.setVagasMaximas(dados.getVagasMaximas());
                    if (dados.getTotalInscritos() != null) {
                        existente.setTotalInscritos(dados.getTotalInscritos());
                    }
                    if (existente.getVagasMaximas() != null && existente.getTotalInscritos() != null) {
                        existente.setLotada(existente.getTotalInscritos() >= existente.getVagasMaximas());
                    }
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/inscrever")
    public ResponseEntity<OficinaSabatina> inscrever(@PathVariable Long id) {
        OficinaSabatina oficina = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Oficina não encontrada"));

        int inscritosAtuais = oficina.getTotalInscritos() != null ? oficina.getTotalInscritos() : 0;
        int maxVagas = oficina.getVagasMaximas() != null ? oficina.getVagasMaximas() : 0;

        if (Boolean.TRUE.equals(oficina.getLotada()) || inscritosAtuais >= maxVagas) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A oficina já atingiu o limite máximo de vagas");
        }

        int novoTotal = inscritosAtuais + 1;
        oficina.setTotalInscritos(novoTotal);
        if (novoTotal >= maxVagas) {
            oficina.setLotada(true);
        }

        return ResponseEntity.ok(repository.save(oficina));
    }
}