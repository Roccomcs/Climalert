package ar.edu.utn.frba.ddsi.climalert.utils;

/**
 * Generador de IDs secuenciales para uso en repositorios en memoria.
 */
public class GeneradorIdSecuencial {

    private long siguiente;

    public GeneradorIdSecuencial() {
        this(1L);
    }

    public GeneradorIdSecuencial(long valorInicial) {
        this.siguiente = valorInicial;
    }

    public long siguiente() {
        return siguiente++;
    }
}
