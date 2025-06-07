package org.ayed.tda.vector;

public class Vector<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector.
     */
    @SuppressWarnings("unchecked")
    public Vector() {
        this.tamanioFisico = 2;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[tamanioFisico];
    }

    /**
     * Constructor de copia de Vector.
     *
     * @param vector Vector a copiar.
     *               No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public Vector(Vector<T> vector) {
        if (vector == null) {
            throw new ExcepcionVector("El vector no puede ser nulo.");
        }
        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[tamanioFisico];

        System.arraycopy(vector.datos, 0, this.datos, 0, tamanioLogico);
    }

    /**
     * Redimensiona la capacidad del vector
     *
     * @param nuevoTamanio nuevo tamanio fisico del vector
     * @throws ExcepcionVector si el tamanio es cero
     *                         o si es negativo
     */
    private void redimensionar(int nuevoTamanio) {
        if (nuevoTamanio < 1) {
            throw new ExcepcionVector("La capacidad debe ser mayor a cero.");
        }

        T[] nuevoVector = (T[]) new Object[nuevoTamanio];
        System.arraycopy(datos, 0, nuevoVector, 0, Math.min(tamanioFisico, nuevoTamanio));

        datos = nuevoVector;
        tamanioFisico = nuevoTamanio;
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        if (tamanioLogico == tamanioFisico) {
            redimensionar(tamanioFisico * 2);
        }
        datos[tamanioLogico] = dato;
        tamanioLogico++;

    }

    /**
     * Agrega un dato al vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * agregar(9, 2);
     * >> [1, 3, 9, 2, 7, 0]
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño del vector.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > tamanioLogico) {
            throw new ExcepcionVector("Índice inválido.");
        }

        if (tamanioLogico == tamanioFisico) {
            redimensionar(tamanioFisico * 2);
        }

        for (int i = tamanioLogico; i > indice; i--) {
            datos[i] = datos[i - 1];
        }

        datos[indice] = dato;
        tamanioLogico++;
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (tamanioLogico == 0) {
            throw new ExcepcionVector("El vector está vacío.");
        }

        T eliminado = datos[tamanioLogico - 1];
        datos[tamanioLogico - 1] = null;
        tamanioLogico--;

        if (tamanioLogico > 0 && tamanioLogico == tamanioFisico / 2) {
            redimensionar(tamanioFisico / 2);
        }

        return eliminado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * eliminar(1);
     * >> [1, 2, 7, 0]
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío,
     *                         o si el índice no es válido.
     */
    public T eliminar(int indice) {
        if (tamanioLogico == 0) {
            throw new ExcepcionVector("El vector está vacío.");
        }
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice inválido.");
        }

        T eliminado = datos[indice];

        for (int i = indice; i < tamanioLogico - 1; i++) {
            datos[i] = datos[i + 1];
        }

        datos[tamanioLogico - 1] = null;
        tamanioLogico--;

        if (tamanioLogico > 0 && tamanioLogico == tamanioFisico / 2) {
            redimensionar(tamanioFisico / 2);
        }

        return eliminado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato en el índice indicado.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice inválido.");
        }
        return datos[indice];
    }

    /**
     * Modifica el dato del vector en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice inválido.");
        }

        datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector.
     *
     * @return el tamaño del vector.
     */
    public int tamanio() {
        return tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo del vector.
     * <p>
     * NOTA: Este método es únicamente para probar
     * el TDA.
     *
     * @return el tamaño máximo del vector.
     */
    public int tamanioMaximo() {
        return tamanioLogico;
    }

    /**
     * Evalúa si el vector está vacío.
     *
     * @return true si el vector está vacío.
     */
    public boolean vacio() {
        return tamanioLogico == 0;
    }
}
