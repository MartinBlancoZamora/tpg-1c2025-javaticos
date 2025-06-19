package org.ayed;

import java.util.Scanner;

import org.ayed.balatro.Clasificacion;
import org.ayed.balatro.Partida;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Clasificacion clasificacion = new Clasificacion("clasificacion.csv");
        clasificacion.cargar();

        int opcion;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Jugar Partida");
            System.out.println("2. Mostrar Clasificación");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    Partida partida = new Partida(scanner);
                    partida.jugar();
                    clasificacion.agregar(partida.obtenerRegistro());
                    break;
                case 2:
                    clasificacion.mostrar();
                    break;
                case 3:
                    clasificacion.guardar();
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida, intenta nuevamente.");
            }
        } while (opcion != 3);
    }
}
