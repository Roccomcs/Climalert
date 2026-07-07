package ar.edu.utn.frba.ddsi.climalert.handlers;

import ar.edu.utn.frba.ddsi.climalert.dto.error.ErrorResponseDto;
import ar.edu.utn.frba.ddsi.climalert.exceptions.climaException.MedicionNoEncontradaException;
import ar.edu.utn.frba.ddsi.climalert.exceptions.climaException.ProveedorClimaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class ClimaExceptionHandler {

    /**
     * Maneja cuando una medicion no es encontrada (404)
     */
    @ExceptionHandler(MedicionNoEncontradaException.class)
    public ResponseEntity<ErrorResponseDto> handlerMedicionNoEncontrada(MedicionNoEncontradaException ex) {
        ErrorResponseDto error = new ErrorResponseDto(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Maneja fallas al comunicarse con el proveedor externo de clima (502)
     */
    @ExceptionHandler(ProveedorClimaException.class)
    public ResponseEntity<ErrorResponseDto> handlerProveedorClima(ProveedorClimaException ex) {
        ErrorResponseDto error = new ErrorResponseDto(ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(error);
    }

    /**
     * Maneja cuando no se encuentra un endpoint (404)
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponseDto> handlerNoHandlerFound(NoHandlerFoundException ex) {
        ErrorResponseDto error = new ErrorResponseDto("El endpoint " + ex.getRequestURL() + " no existe");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
