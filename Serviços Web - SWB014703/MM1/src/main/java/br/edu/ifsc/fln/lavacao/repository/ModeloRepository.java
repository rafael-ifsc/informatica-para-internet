package br.edu.ifsc.fln.lavacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.fln.lavacao.model.Modelo;

public interface ModeloRepository extends JpaRepository<Modelo, Integer> {
}
