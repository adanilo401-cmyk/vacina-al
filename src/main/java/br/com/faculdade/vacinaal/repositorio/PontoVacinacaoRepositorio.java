package br.com.faculdade.vacinaal.repositorio;

import br.com.faculdade.vacinaal.modelo.PontoVacinacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PontoVacinacaoRepositorio extends JpaRepository<PontoVacinacao, Long> {
    List<PontoVacinacao> findByCidadeIdOrderByNomeAsc(Long cidadeId);
}
