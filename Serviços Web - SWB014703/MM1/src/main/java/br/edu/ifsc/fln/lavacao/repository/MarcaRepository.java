package br.edu.ifsc.fln.lavacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.fln.lavacao.model.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {
}
