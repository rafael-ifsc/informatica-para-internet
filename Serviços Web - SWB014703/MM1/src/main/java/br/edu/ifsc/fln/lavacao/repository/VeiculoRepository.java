package br.edu.ifsc.fln.lavacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.fln.lavacao.model.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    boolean existsByPlaca(String placa);

    boolean existsByPlacaAndIdNot(String placa, Integer id);
}
