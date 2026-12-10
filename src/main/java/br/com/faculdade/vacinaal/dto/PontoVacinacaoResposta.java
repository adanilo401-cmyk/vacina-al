package br.com.faculdade.vacinaal.dto;

public record PontoVacinacaoResposta(
        Long id,
        String nome,
        String endereco,
        String telefone,
        String horarioAtendimento,
        String vacinas,
        Long cidadeId,
        String cidade
) {}
