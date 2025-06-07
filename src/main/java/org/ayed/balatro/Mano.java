package org.ayed.balatro;



import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.ayed.tda.numeroGrande.NumeroGrande;



public class Mano {
    private static final int MAX_CARTAS = 5;
    private static final int MAX_JOKERS = 5;
    private static final String RUTA = "resultados.csv";
    private static final String SEPARADOR = ",";

    private Carta[] cartas;
    private Joker[] jokers;
    private int cantidadCartas;
    private int cantidadJokers;

    /**
     * Constructor que inicializa la mano vacía.
     */
    public Mano() {
        cartas = new Carta[MAX_CARTAS];
        jokers = new Joker[MAX_JOKERS];
        cantidadCartas = 0;
        cantidadJokers = 0;
    }

    /**
     * Agrega una nueva carta a la mano, si no se ha alcanzado el límite.
     */
    public void agregarCarta() {
        if (cantidadCartas < MAX_CARTAS) {
            cartas[cantidadCartas] = new Carta();
            cantidadCartas++;
        } else {
            System.out.println("No se pueden agregar más de " + MAX_CARTAS + " cartas.");
        }
    }

    /**
     * Agrega un Joker a la colección, si no se ha alcanzado el límite.
     */
    public void agregarJoker() {
        if (cantidadJokers < MAX_JOKERS) {
            jokers[cantidadJokers] = new Joker();
            cantidadJokers++;
        } else {
            System.out.println("No se pueden agregar más de " + MAX_JOKERS + " Jokers.");
        }
    }

    /**
     * Elimina un Joker si hay al menos uno en la colección.
     */
    public void quitarJoker() {
        if (cantidadJokers > 0) {
            cantidadJokers--;
            jokers[cantidadJokers] = null;
            System.out.println("Joker eliminado.");
        } else {
            System.out.println("No hay Jokers para quitar.");
        }
    }

    /**
     * Simula la mano y calcula el puntaje usando NumeroGrande.
     */
    public void simularMano() {
        if (cantidadCartas == 0) {
            System.out.println("No hay cartas en la mano.");
            return;
        }


        NumeroGrande sumaCartas = new NumeroGrande("0");
        for (int i = 0; i < cantidadCartas; i++) {
            sumaCartas = sumaCartas.sumar(new NumeroGrande(String.valueOf(cartas[i].obtenerValor())));
        }

        NumeroGrande sumaJokers = new NumeroGrande("0");
        for (int i = 0; i < cantidadJokers; i++) {
            sumaJokers = sumaJokers.sumar(new NumeroGrande(String.valueOf(jokers[i].obtenerValor())));
        }


        if (sumaJokers.toString().equals("0")) {
            sumaJokers = new NumeroGrande("1");
        }

        NumeroGrande puntaje = sumaCartas.multiplicar(sumaJokers);
        System.out.println("Suma de cartas: " + sumaCartas);
        System.out.println("Suma de jokers: " + sumaJokers);
        System.out.println("---------------");
        System.out.println("Puntaje de la mano: " + puntaje);

        guardarPuntaje(sumaCartas, sumaJokers, puntaje);
    }

    /**
     * Guarda el puntaje de la mano en un archivo CSV llamado "resultados.csv".
     * Formato de guardado: FECHA_Y_HORA, VALOR_CARTAS, VALOR_JOKERS, PUNTAJE.
     *
     * @param sumaCartas La suma total de los valores de las cartas.
     * @param sumaJokers La suma total de los valores de los jokers.
     * @param puntaje El resultado final del cálculo.
     */
    private void guardarPuntaje(NumeroGrande sumaCartas, NumeroGrande sumaJokers, NumeroGrande puntaje) {
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String linea = fechaHora + SEPARADOR + sumaCartas + SEPARADOR + sumaJokers + SEPARADOR + puntaje + "\n";

        try (FileWriter writer = new FileWriter(RUTA, true)) {
            writer.write(linea);
        } catch (IOException e) {
            System.out.println("Error al guardar el puntaje: " + e.getMessage());
        }
    }
}
