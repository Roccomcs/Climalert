package ar.edu.utn.frba.ddsi.climalert.exceptions.climaException;

/**
 * Excepcion lanzada cuando falla la comunicacion con el proveedor
 * meteorologico externo.
 */
public class ProveedorClimaException extends RuntimeException {

    public ProveedorClimaException(String mensaje) {
        super(mensaje);
    }

    public ProveedorClimaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
