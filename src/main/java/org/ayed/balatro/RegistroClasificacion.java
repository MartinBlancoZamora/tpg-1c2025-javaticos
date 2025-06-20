package org.ayed.balatro;

public class RegistroClasificacion {
    String fechaHora;
    String jugador;
    int puntaje;
    int ronda;

    public RegistroClasificacion(String fechaHora, String jugador, int puntaje, int ronda) {
        this.fechaHora = fechaHora;
        this.jugador = jugador;
        this.puntaje = puntaje;
        this.ronda = ronda;
    }

    @Override
    public String toString() {
        return fechaHora + "," + jugador + "," + puntaje + "," + ronda;
    }
} 
