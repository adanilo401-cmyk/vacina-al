package br.com.faculdade.vacinaal.controlador;

import br.com.faculdade.vacinaal.dto.CidadeResposta;
import br.com.faculdade.vacinaal.servico.CidadeServico;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cidades")
public class CidadeControlador {
    private final CidadeServico servico;

    public CidadeControlador(CidadeServico servico) {
        this.servico = servico;
    }

    @GetMapping
    public List<CidadeResposta> listarTodas() {
        return servico.listarTodas();
    }

    @GetMapping("/{id}")
    public CidadeResposta buscarPorId(@PathVariable Long id) {
        return servico.buscarPorId(id);
    }
}
