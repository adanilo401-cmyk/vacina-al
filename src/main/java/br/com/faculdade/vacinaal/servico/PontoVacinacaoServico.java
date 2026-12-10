
package br.com.faculdade.vacinaal.servico;

import br.com.faculdade.vacinaal.dto.PontoVacinacaoResposta;
import br.com.faculdade.vacinaal.modelo.Cidade;
import br.com.faculdade.vacinaal.modelo.PontoVacinacao;
import br.com.faculdade.vacinaal.repositorio.PontoVacinacaoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PontoVacinacaoServico {
    private final PontoVacinacaoRepositorio repositorio;
    private final CidadeServico cidadeServico;

    public PontoVacinacaoServico(PontoVacinacaoRepositorio repositorio, CidadeServico cidadeServico) {
        this.repositorio = repositorio;
        this.cidadeServico = cidadeServico;
    }

    @Transactional(readOnly = true)
    public List<PontoVacinacaoResposta> listarPorCidade(Long cidadeId) {
        Cidade cidade = cidadeServico.encontrarCidade(cidadeId);
        return repositorio.findByCidadeIdOrderByNomeAsc(cidade.getId())
                .stream().map(this::paraResposta).toList();
    }

    private PontoVacinacaoResposta paraResposta(PontoVacinacao ponto) {
        return new PontoVacinacaoResposta(
                ponto.getId(), ponto.getNome(), ponto.getEndereco(), ponto.getTelefone(),
                ponto.getHorarioAtendimento(), ponto.getVacinas(),
                ponto.getCidade().getId(), ponto.getCidade().getNome()
        );
    }
}
