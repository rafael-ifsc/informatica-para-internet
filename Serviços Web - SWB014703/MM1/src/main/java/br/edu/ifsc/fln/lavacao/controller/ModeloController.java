package br.edu.ifsc.fln.lavacao.controller;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsc.fln.lavacao.model.Marca;
import br.edu.ifsc.fln.lavacao.model.Modelo;
import br.edu.ifsc.fln.lavacao.repository.MarcaRepository;
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    private final ModeloRepository repository;
    private final MarcaRepository marcaRepository;

    public ModeloController(ModeloRepository repository, MarcaRepository marcaRepository) {
        this.repository = repository;
        this.marcaRepository = marcaRepository;
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody Modelo modelo) {
        Marca marca = buscarMarca(modelo.getMarca());
        if (marca == null) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Marca não informada ou inexistente."));
        }
        modelo.setId(null);
        modelo.setMarca(marca);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(modelo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Modelo> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Modelo> listar() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Integer id, @Valid @RequestBody Modelo dados) {
        Modelo existente = repository.findById(id).orElse(null);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        Marca marca = buscarMarca(dados.getMarca());
        if (marca == null) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Marca não informada ou inexistente."));
        }
        existente.setDescricao(dados.getDescricao());
        existente.setMarca(marca);
        existente.setCategoria(dados.getCategoria());
        existente.setMotor(dados.getMotor());
        return ResponseEntity.ok(repository.save(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        try {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("erro", "Não é possível remover: o registro está sendo usado por outro cadastro."));
        }
    }

    private Marca buscarMarca(Marca marca) {
        if (marca == null || marca.getId() == null) {
            return null;
        }
        return marcaRepository.findById(marca.getId()).orElse(null);
    }
}
