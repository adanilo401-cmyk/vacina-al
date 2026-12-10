package br.com.faculdade.vacinaal.servico;

import br.com.faculdade.vacinaal.dto.CidadeResposta;
import br.com.faculdade.vacinaal.modelo.Cidade;
import br.com.faculdade.vacinaal.repositorio.CidadeRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CidadeServico {
    private final CidadeRepositorio repositorio;

    public CidadeServico(CidadeRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<CidadeResposta> listarTodas() {
        return repositorio.findAll().stream()
                .sorted((a, b) -> a.getNome().compareToIgnoreCase(b.getNome()))
                .map(this::paraResposta)
                .toList();
    }

    public CidadeResposta buscarPorId(Long id) {
        return paraResposta(encontrarCidade(id));
    }

    public Cidade encontrarCidade(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Cidade não encontrada: " + id));
    }

    private CidadeResposta paraResposta(Cidade cidade) {
        return new CidadeResposta(cidade.getId(), cidade.getNome(), cidade.getEstado());
    }
}
