package org.ayed;

import org.ayed.balatro.Mano;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Mano mano = new Mano();

        while (true) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Agregar Carta");
            System.out.println("2. Agregar Joker");
            System.out.println("3. Quitar Joker");
            System.out.println("4. Simular Mano");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    mano.agregarCarta();
                    break;
                case 2:
                    mano.agregarJoker();
                    break;
                case 3:
                    mano.quitarJoker();
                    break;
                case 4:
                    mano.simularMano();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida, intenta nuevamente.");
            }
        }
    }
}
