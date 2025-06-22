package org.ayed.tda.lista;

import org.ayed.tda.iterador.ExcepcionNoHayDato;
import org.ayed.tda.iterador.ExcepcionOperacionNoPermitida;
import org.ayed.tda.iterador.Iterador;

class IteradorLista<T> implements Iterador<T> {

    private Lista<T> lista;
    private Nodo<T> cursor;
    private int indice;

    /**
     * Constructor de Iter.
     *
     * @param lista Lista a iterar.
     */
    IteradorLista(Lista<T> lista) {

        this.lista = lista;
        this.indice = 0;
        if (lista.tamanio() > 0) {
            this.cursor = lista.getNodo(indice);
        } else {
            this.cursor = null;
        }
    }

    /**
     * Constructor de Iter.
     *
     * @param lista Lista a iterar.
     * @param indice Índice inicial del iterador.
     */
    IteradorLista(Lista<T> lista, int indice) {
        this.lista = lista;
        this.indice = indice;
        if (indice >= 0 && indice < lista.tamanio()) {
            this.cursor = lista.getNodo(indice);
        } else {
            this.cursor = null;
        }
    }

    @Override
    public T dato() {
        if (cursor == null) {
            throw new ExcepcionNoHayDato("No hay dato en la posición actual.");
        }
        return cursor.getDato();
    }

    @Override
    public boolean haySiguiente() {
        return indice < lista.tamanio();
    }

    @Override
    public void siguiente() {
        if (!haySiguiente()) {
            throw new ExcepcionNoHayDato("No hay siguiente.");
        }
        indice++;
        if (indice < lista.tamanio()) {
            cursor = lista.getNodo(indice);
        } else {
            cursor = null; // llegamos al final
        }
    }

    @Override
    public boolean hayAnterior() {
        return indice > 0;
    }

    @Override
    public void anterior() {
        if (!hayAnterior()) {
            throw new ExcepcionNoHayDato("No hay anterior.");
        }
        indice--;
        cursor = lista.getNodo(indice);

    }

    public void agregar(T dato) {
        try {
            lista.agregar(dato, indice); // Insertar en la posición actual
            indice++;                    // Avanzar a la posición siguiente
            if (indice < lista.tamanio()) {
                cursor = lista.getNodo(indice); // Actualizar cursor a la nueva posición
            } else {
                cursor = null; // Si estamos más allá del final
            }
        } catch (Exception e) {
            throw new ExcepcionOperacionNoPermitida("No se pudo agrergar el dato.");
        }
    }

    public void modificarDato(T dato) {
        if (cursor == null) {
            throw new ExcepcionNoHayDato("No hay dato para modificar.");
        }
        cursor.setDato(dato);
    }

    @Override
    public T eliminar() {
        if (cursor == null) {
            throw new ExcepcionNoHayDato("No hay dato para eliminar.");
        }

        T datoEliminado = cursor.getDato();
        lista.eliminar(indice);

        if (indice >= lista.tamanio()) {
            cursor = null;
        } else {
            cursor = lista.getNodo(indice);
        }

        return datoEliminado;
    }
}
