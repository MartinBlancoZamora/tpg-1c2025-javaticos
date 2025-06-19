package org.ayed.balatro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.ayed.tda.vector.Vector;

public class Clasificacion {
    private final String archivo;
    private final Vector<RegistroClasificacion> clasificacion = new Vector<>();

    public Clasificacion(String archivo) {
        this.archivo = archivo;
    }

    public void agregar(RegistroClasificacion registro) {
        clasificacion.agregar(registro);
    }

    public void mostrar() {
        ordenarPorPuntaje();
        System.out.println("\n--- Tabla de Clasificación ---");
        for (int i = 0; i < clasificacion.tamanio(); i++) {
            RegistroClasificacion r = clasificacion.dato(i);
            String estado = r.ronda == 3 ? "GANÓ" : "NO GANÓ";
            System.out.println("Jugador: " + r.jugador + " | Puntaje: " + r.puntaje +
                               " | Fecha: " + r.fechaHora + " | Ronda: " + r.ronda +
                               " | Estado: " + estado);
        }
    }

    public void cargar() {
        File f = new File(archivo);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 4) {
                    RegistroClasificacion r = new RegistroClasificacion(
                        partes[0], partes[1], Integer.parseInt(partes[2]), Integer.parseInt(partes[3]));
                    clasificacion.agregar(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar la clasificación: " + e.getMessage());
        }
    }

    public void guardar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (int i = 0; i < clasificacion.tamanio(); i++) {
                bw.write(clasificacion.dato(i).toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar la clasificación: " + e.getMessage());
        }
    }

    private void ordenarPorPuntaje() {
        for (int i = 0; i < clasificacion.tamanio() - 1; i++) {
            for (int j = 0; j < clasificacion.tamanio() - i - 1; j++) {
                RegistroClasificacion a = clasificacion.dato(j);
                RegistroClasificacion b = clasificacion.dato(j + 1);
                if (a.puntaje < b.puntaje) {
                    clasificacion.modificarDato(a, j + 1);
                    clasificacion.modificarDato(b, j);
                }
            }
        }
    }
}