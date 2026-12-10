
package br.com.faculdade.vacinaal.controlador;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class TratamentoErros {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> tratarStatus(ResponseStatusException erro) {
        HttpStatus status = HttpStatus.valueOf(erro.getStatusCode().value());

        return ResponseEntity.status(status).body(Map.of(
                "dataHora", LocalDateTime.now().toString(),
                "status", status.value(),
                "erro", status.getReasonPhrase(),
                "mensagem", erro.getReason() == null
                        ? "Solicitação não concluída."
                        : erro.getReason()
        ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> tratarErroGeral(Exception erro) {

        // Exibe o erro completo no terminal para facilitar o diagnóstico.
        erro.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "dataHora", LocalDateTime.now().toString(),
                "status", 500,
                "erro", "Erro interno",
                "mensagem", "Ocorreu um erro interno na aplicação."
        ));
    }
}
