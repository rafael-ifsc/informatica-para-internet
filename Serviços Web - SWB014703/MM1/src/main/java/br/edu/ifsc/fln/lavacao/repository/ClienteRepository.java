package br.edu.ifsc.fln.lavacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.fln.lavacao.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
