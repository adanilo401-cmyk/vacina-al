package br.com.faculdade.vacinaal.repositorio;

import br.com.faculdade.vacinaal.modelo.Cidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CidadeRepositorio extends JpaRepository<Cidade, Long> {
    Optional<Cidade> findByNomeIgnoreCase(String nome);
}
