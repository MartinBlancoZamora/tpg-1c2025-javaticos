package org.ayed.balatro;

/**
 * La clase {@code RegistroClasificacion} representa un registro individual
 * de una tabla de resultados de partidas.
 *
 * Cada registro almacena:
 * Fecha y hora en que se registró el puntaje.
 * Nombre del jugador.
 * Puntaje obtenido.
 * Ronda en la que se alcanzó dicho puntaje.
 *
 *
 *
 */
public class RegistroClasificacion {
    String fechaHora;
    String jugador;
    int puntaje;
    int ronda;

    /**
     * Crea un nuevo registro de clasificación.
     *
     * @param fechaHora fecha y hora del registro (formato libre, por ejemplo: "2025-06-21 10:35")
     * @param jugador   nombre del jugador
     * @param puntaje   puntaje obtenido por el jugador
     * @param ronda     número de ronda en que se alcanzó el puntaje
     */
    public RegistroClasificacion(String fechaHora, String jugador, int puntaje, int ronda) {
        this.fechaHora = fechaHora;
        this.jugador = jugador;
        this.puntaje = puntaje;
        this.ronda = ronda;
    }

    /**
     * Devuelve una representación del registro en formato CSV.
     *
     * @return una cadena con los campos separados por comas: fechaHora,jugador,puntaje,ronda
     */
    @Override
    public String toString() {
        return fechaHora + "," + jugador + "," + puntaje + "," + ronda;
    }
} 
