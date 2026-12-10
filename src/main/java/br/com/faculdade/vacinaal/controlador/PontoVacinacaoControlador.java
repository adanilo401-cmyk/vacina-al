package br.com.faculdade.vacinaal.controlador;

import br.com.faculdade.vacinaal.dto.PontoVacinacaoResposta;
import br.com.faculdade.vacinaal.servico.PontoVacinacaoServico;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pontos-vacinacao")
public class PontoVacinacaoControlador {
    private final PontoVacinacaoServico servico;

    public PontoVacinacaoControlador(PontoVacinacaoServico servico) {
        this.servico = servico;
    }

    @GetMapping("/{cidadeId}")
    public List<PontoVacinacaoResposta> listarPorCidade(@PathVariable Long cidadeId) {
        return servico.listarPorCidade(cidadeId);
    }
}
