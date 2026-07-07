package ar.edu.utn.frba.ddsi.climalert.exceptions.climaException;

/**
 * Excepcion lanzada cuando no se encuentra una medicion climatica.
 */
public class MedicionNoEncontradaException extends RuntimeException {

    public MedicionNoEncontradaException(Long id) {
        super("Medicion climatica no encontrada con ID: " + id);
    }

    public MedicionNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
