package es.iesteis.inventario.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice(assignableTypes = ProductoApi.class)
public class ErroresApi {
    public record ErrorCampo(String campo, String mensaje) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail validacion(MethodArgumentNotValidException ex) {
        var problema = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problema.setTitle("Datos de entrada inválidos");
        problema.setProperty("errores", ex.getBindingResult().getFieldErrors().stream()
            .map(error -> new ErrorCampo(error.getField(), error.getDefaultMessage()))
            .toList());
        return problema;
    }
}
