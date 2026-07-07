package ar.edu.utn.frba.ddsi.climalert.external.weather;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;

/**
 * Abstraccion del proveedor meteorologico externo. Desacopla al resto del
 * sistema de WeatherAPI (facilita tests y futuros cambios de proveedor).
 */
public interface WeatherProviderService {

    /**
     * Obtiene el clima actual de la ubicacion configurada.
     *
     * @return una medicion lista para almacenar.
     */
    MedicionClima obtenerClimaActual();
}
