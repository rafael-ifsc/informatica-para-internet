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

import br.edu.ifsc.fln.lavacao.model.Cliente;
import br.edu.ifsc.fln.lavacao.model.Cor;
import br.edu.ifsc.fln.lavacao.model.Modelo;
import br.edu.ifsc.fln.lavacao.model.Veiculo;
import br.edu.ifsc.fln.lavacao.repository.ClienteRepository;
import br.edu.ifsc.fln.lavacao.repository.CorRepository;
import br.edu.ifsc.fln.lavacao.repository.ModeloRepository;
import br.edu.ifsc.fln.lavacao.repository.VeiculoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoRepository repository;
    private final ModeloRepository modeloRepository;
    private final CorRepository corRepository;
    private final ClienteRepository clienteRepository;

    public VeiculoController(VeiculoRepository repository, ModeloRepository modeloRepository,
                             CorRepository corRepository, ClienteRepository clienteRepository) {
        this.repository = repository;
        this.modeloRepository = modeloRepository;
        this.corRepository = corRepository;
        this.clienteRepository = clienteRepository;
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody Veiculo veiculo) {
        if (repository.existsByPlaca(veiculo.getPlaca())) {
            return placaDuplicada();
        }
        String erro = carregarAssociacoes(veiculo, veiculo);
        if (erro != null) {
            return ResponseEntity.badRequest().body(Map.of("erro", erro));
        }
        veiculo.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(veiculo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Veiculo> listar() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Integer id, @Valid @RequestBody Veiculo dados) {
        Veiculo existente = repository.findById(id).orElse(null);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        if (repository.existsByPlacaAndIdNot(dados.getPlaca(), id)) {
            return placaDuplicada();
        }
        String erro = carregarAssociacoes(dados, existente);
        if (erro != null) {
            return ResponseEntity.badRequest().body(Map.of("erro", erro));
        }
        existente.setPlaca(dados.getPlaca());
        existente.setObservacoes(dados.getObservacoes());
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

    private String carregarAssociacoes(Veiculo origem, Veiculo destino) {
        Modelo modelo = origem.getModelo() == null || origem.getModelo().getId() == null ? null
                : modeloRepository.findById(origem.getModelo().getId()).orElse(null);
        if (modelo == null) {
            return "Modelo não informado ou inexistente.";
        }
        Cor cor = origem.getCor() == null || origem.getCor().getId() == null ? null
                : corRepository.findById(origem.getCor().getId()).orElse(null);
        if (cor == null) {
            return "Cor não informada ou inexistente.";
        }
        Cliente proprietario = origem.getProprietario() == null || origem.getProprietario().getId() == null ? null
                : clienteRepository.findById(origem.getProprietario().getId()).orElse(null);
        if (proprietario == null) {
            return "Proprietário não informado ou inexistente.";
        }
        destino.setModelo(modelo);
        destino.setCor(cor);
        destino.setProprietario(proprietario);
        return null;
    }

    private ResponseEntity<?> placaDuplicada() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("erro", "Já existe um veículo com a placa informada."));
    }
}
