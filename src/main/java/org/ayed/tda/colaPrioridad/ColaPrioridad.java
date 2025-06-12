package org.ayed.tda.colaPrioridad;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.vector.Vector;

public class ColaPrioridad<T> {
    // NOTA: Implementar el vector con factor-of-two
    // para tener complejidades logarítmicas.
    private Vector<T> datos;
    private Comparador<T> comparador;

    /**
     * Constructor de ColaPrioridad.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionColaPrioridad si el comparador es nulo.
     */
    public ColaPrioridad(Comparador<T> comparador) {
        if (comparador == null) {
            throw new ExcepcionColaPrioridad("El comparador no puede ser nulo");
        }

        this.comparador = comparador;
        this.datos = new Vector<>();
    }

    /**
     * Constructor de copia de ColaPrioridad.
     *
     * @param colaPrioridad Cola a copiar.
     *                      No puede ser nula.
     * @throws ExcepcionColaPrioridad si la cola es nula.
     */
    public ColaPrioridad(ColaPrioridad<T> colaPrioridad) {
        if (colaPrioridad == null) {
            throw new ExcepcionColaPrioridad("La cola no puede ser nula.");
        }

        this.comparador = colaPrioridad.comparador;
        this.datos = new Vector<>(colaPrioridad.datos);
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia arriba, comparando el dato actual
     * con su padre, hasta cumplir con el invariante.
     * Inicia en el último dato del vector.
     */
    private void heapificarHaciaArriba() {
        int indice = datos.tamanio() - 1;
        boolean debeSubir = true;

        while (indice > 0 && debeSubir) {
            int indicePadre = (indice - 1) / 2;

            T actual = datos.dato(indice);
            T padre = datos.dato(indicePadre);

            if (comparador.comparar(actual, padre) > 0) {
                datos.modificarDato(padre, indice);
                datos.modificarDato(actual, indicePadre);
                indice = indicePadre;
            } else {
                debeSubir = false;
            }
        }
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia abajo, comparando el dato actual
     * con el hijo con mayor prioridad, hasta cumplir con el
     * invariante. Inicia en el primer dato del vector.
     */
    private void heapificarHaciaAbajo() {
        int indice = 0;
        int tamanio = datos.tamanio();

        boolean debeBajar = true;

        while (debeBajar) {
            int hijoIzq = 2 * indice + 1;
            int hijoDer = 2 * indice + 2;
            int mayor = indice;

            if (hijoIzq < tamanio &&
                    comparador.comparar(datos.dato(hijoIzq), datos.dato(mayor)) > 0) {
                mayor = hijoIzq;
            }

            if (hijoDer < tamanio &&
                    comparador.comparar(datos.dato(hijoDer), datos.dato(mayor)) > 0) {
                mayor = hijoDer;
            }

            if (mayor != indice) {
                T temp = datos.dato(indice);
                datos.modificarDato(datos.dato(mayor), indice);
                datos.modificarDato(temp, mayor);
                indice = mayor;
            } else {
                debeBajar = false;
            }
        }
    }

    /**
     * Agrega el dato a la cola, manteniendo el invariante
     * del Heap.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        datos.agregar(dato);
        heapificarHaciaArriba();
    }

    /**
     * Elimina el siguiente dato de la cola (mayor prioridad),
     * manteniendo el invariante del Heap.
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T eliminar() {
        if (datos.vacio()) {
            throw new ExcepcionColaPrioridad("La cola está vacía.");
        }

        T datoEliminado = datos.dato(0);

        if (datos.tamanio() == 1) {
            datos.eliminar();
        } else {
            T ultimo = datos.eliminar();
            datos.modificarDato(ultimo, 0);
            heapificarHaciaAbajo();
        }

        return datoEliminado;
    }

    /**
     * Obtiene el siguiente dato de la cola (mayor prioridad).
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T siguiente() {
        if (datos.vacio()) {
            throw new ExcepcionColaPrioridad("La cola está vacía.");
        }
        return datos.dato(0);
    }

    /**
     * Obtiene el tamaño de la cola.
     *
     * @return el tamaño de la cola.
     */
    public int tamanio() {
        return datos.tamanio();
    }

    /**
     * Evalúa si la cola está vacía.
     *
     * @return true si la cola está vacía.
     */
    public boolean vacio() {
        return datos.vacio();
    }
}
