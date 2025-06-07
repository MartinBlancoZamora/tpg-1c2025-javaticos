package org.ayed.tda.lista;

import org.ayed.tda.iterador.Iterador;

public class Lista<T> {

    Nodo<T> primero;
    Nodo<T> ultimo;
    int cantidadDatos;

    /**
     * Constructor de Lista.
     */
    public Lista() {
        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de la clase Lista con nodos predefinidos.
     * <p>
     * Este constructor permite crear una lista con referencias específicas al
     * primer y último nodo, y una cantidad de datos determinada. Útil en casos
     * especiales como clonación profunda o pruebas.
     *
     * @param primero el nodo que será el primero de la lista
     * @param ultimo el nodo que será el último de la lista
     * @param cantidadDatos la cantidad de elementos que contiene la lista
     */
    public Lista(Nodo<T> primero, Nodo<T> ultimo, int cantidadDatos) {
        this.primero = primero;
        this.ultimo = ultimo;
        this.cantidadDatos = cantidadDatos;
    }

    /**
     * Constructor de copia de Lista.
     *
     * @param lista Lista a copiar. No puede ser nula.
     * @throws ExcepcionLista si la lista es nula.
     */
    public Lista(Lista<T> lista) {
        if (lista == null) {
            throw new ExcepcionLista("Constructor Lista: La lista a compar no puede ser nula");
        }

        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;

        Nodo<T> actual = lista.primero;

        while (actual != null) {
            this.agregar(actual.getDato());
            actual = actual.getSiguiente();

        }

    }

    public Nodo<T> getPrimero() {
        return primero;
    }

    public void setPrimero(Nodo<T> primero) {
        this.primero = primero;
    }

    public Nodo<T> getUltimo() {
        return ultimo;
    }

    public void setUltimo(Nodo<T> ultimo) {
        this.ultimo = ultimo;
    }

    public int getCantidadDatos() {
        return cantidadDatos;
    }

    public void setCantidadDatos(int cantidadDatos) {
        this.cantidadDatos = cantidadDatos;
    }

    /**
     * Agrega un dato al final de la lista.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (this.primero == null) {

            this.primero = nuevo;
            this.ultimo = nuevo;
        } else {
            // Lista no vacía: enlazar al final y actualizar 'ultimo'.
            this.ultimo.setSiguiente(nuevo);
            this.ultimo = nuevo;
        }
        this.cantidadDatos++;
    }

    /**
     * Agrega un dato a la lista en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * agregar(4, 1);
     * >> 0 -> 4 -> 1 -> 5 -> 3
     * }
     * </pre>
     *
     * @param dato Dato a agregar.
     * @param indice Índice en el que se inserta el dato. No puede ser negativo.
     * No puede ser mayor que el tamaño de la lista.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > cantidadDatos) {
            throw new ExcepcionLista("El indice inválido es: " + indice);
        }

        Nodo<T> nuevo = new Nodo<>(dato);

        if (indice == 0) {
            nuevo.setSiguiente(primero);
            primero = nuevo;
            if (cantidadDatos == 0) {
                ultimo = nuevo;
            }
        } else {
            Nodo<T> actual = primero;
            for (int i = 0; i < indice - 1; i++) {
                actual = actual.getSiguiente();
            }
            nuevo.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(nuevo);
            if (indice == cantidadDatos) {
                ultimo = nuevo;

            }

        }

        cantidadDatos++;
    }

    /**
     * Elimina el último dato de la lista
     *
     * @return el dato eliminado.
     * @throws ExcepcionLista si la lista está vacía.
     */
    public T eliminar() {
        // Implementar.
        return (T) new Object();
    }

    /**
     * Elimina el dato de la lista en el índice indicado por parámetro.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * eliminar(1);
     * >> 0 -> 5 -> 3
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar. No puede ser negativo. No puede
     * ser mayor o igual que el tamaño de la lista.
     * @return el dato eliminado.
     */
    public T eliminar(int indice) {
        // Implementar.
        return (T) new Object();
    }

    /**
     * Obtiene el dato de la lista en el índice indicado.
     *
     * @param indice Índice del dato a obtener. No puede ser negativo. No puede
     * ser mayor o igual que el tamaño de la lista.
     * @return el dato en el índice indicado.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public T dato(int indice) {
        // Implementar.
        return (T) new Object();
    }

    /**
     * Modifica el dato de la lista en el índice indicado por el dato indicado
     * por parámetro.
     *
     * @param indice Índice del dato a modificar. No puede ser negativo. No
     * puede ser mayor o igual que el tamaño de la lista.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        // Implementar.
    }

    /**
     * Obtiene el tamaño de la lista.
     *
     * @return el tamaño de la lista.
     */
    public int tamanio() {
        // Implementar.
        return 0;
    }

    /**
     * Evalúa si la lista está vacía.
     *
     * @return true si la lista está vacía.
     */
    public boolean vacio() {
        // Implementar.
        return true;
    }

    /**
     * Obtiene un iterador bidireccional posicionado en el primer dato de la
     * lista.
     *
     * @return el iterador.
     * @see Iterador
     */
    public Iterador<T> iterador() {
        // Implementar.
        return (Iterador<T>) new Object();
    }

    /**
     * Obtiene un iterador bidireccional posicionado en el índice indicado por
     * parámetro.
     *
     * @param indice Índice del nodo inicial del iterador. No puede ser
     * negativo. No puede ser mayor que el tamaño de la lista.
     * @return el iterador.
     * @throws ExcepcionLista si el índice no es válido.
     * @see Iterador
     */
    public Iterador<T> iterador(int indice) {
        // Implementar.
        return (Iterador<T>) new Object();
    }
}
