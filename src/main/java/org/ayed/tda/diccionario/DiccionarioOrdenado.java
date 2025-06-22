package org.ayed.tda.diccionario;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.lista.Cola;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.tupla.Tupla;

/**
 * Diccionario asociativo (clave, valor) que mantiene
 * el orden de los datos en base a su clave y al
 * comparador utilizado. Está implementado con un
 * árbol binario de búsqueda no balanceado.
 *
 * @param <C> El tipo de dato de la clave.
 *            Este tipo debe ser comparable.
 * @param <V> El tipo de dato del valor.
 *            Este tipo no necesita ser comparable obligatoriamente,
 *            pero puede ser útil para el usuario si se decide
 *            implementar métodos para consultar si un valor está
 *            en el diccionario.
 */
public class DiccionarioOrdenado<C, V> {
    private Nodo<C, V> raiz;
    private Comparador<C> comparador;
    private int cantidadDatos;

    /**
     * Constructor.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionDiccionario si el comparador es nulo.
     */
    public DiccionarioOrdenado(Comparador<C> comparador) {
        if (comparador == null) {
            throw new ExcepcionDiccionario("El comparador no puede ser nulo");
        }
        this.comparador = comparador;
        this.raiz = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de copia de DiccionarioOrdenado.
     * <p>
     * TIP: Implementar un método que clone un subárbol.
     *
     * @param diccionarioOrdenado Diccionario a copiar.
     *                            No puede ser nulo.
     * @throws ExcepcionDiccionario si el diccionario es nulo.
     */
    public DiccionarioOrdenado(DiccionarioOrdenado<C, V> diccionarioOrdenado) {
        if (diccionarioOrdenado == null) {
            throw new ExcepcionDiccionario("El diccionario a copiar no puede ser nulo");
        }

        this.comparador = diccionarioOrdenado.comparador;
        this.raiz = copiarRecursivo(diccionarioOrdenado.raiz, null);  // el padre de la raíz es null
    }



    private Nodo<C, V> copiarRecursivo(Nodo<C, V> nodoOriginal, Nodo<C, V> padreNuevo) {
        if (nodoOriginal == null) return null;

        Nodo<C, V> nuevoNodo = new Nodo<>(nodoOriginal.clave, nodoOriginal.valor);
        nuevoNodo.padre = padreNuevo;

        nuevoNodo.hijoIzquierdo = copiarRecursivo(nodoOriginal.hijoIzquierdo, nuevoNodo);
        nuevoNodo.hijoDerecho = copiarRecursivo(nodoOriginal.hijoDerecho, nuevoNodo);

        return nuevoNodo;
    }

    /**
     * Obtiene el sucesor inmediato del nodo.
     *
     * @param nodo Nodo inicial.
     * @return el sucesor inmediato.
     */
    private Nodo<C, V> obtenerSucesorInmediato(Nodo<C, V> nodo) {
        while (nodo.hijoIzquierdo != null) {
            nodo = nodo.hijoIzquierdo;
        }
        return nodo;
    }

    /**
     * Agrega un mapeo {clave, valor} al diccionario.
     * Si ya existía la clave en el diccionario, reemplaza
     * el valor anterior y lo devuelve.
     *
     * @param clave Clave a agregar.
     * @param valor Valor a agregar.
     * @return el valor anterior. Si no había un valor
     * anterior, devuelve null.
     *  * Diccionario asociativo (clave, valor) que mantiene
     *  * el orden de los datos en base a su clave y al
     *  * comparador utilizado. Está implementado con un
     *  * árbol binario de búsqueda no balanceado.,
     */
    public V agregar(C clave, V valor) {

        if (clave == null) throw new ExcepcionDiccionario("la clave no puede ser nula");
        V[] anterior = (V[]) new Object[1];
        this.raiz = agregar(this.raiz, clave, valor, anterior);
        if (anterior[0] == null) cantidadDatos++;
        return anterior[0];

    }

    private Nodo<C, V> agregar(Nodo<C, V> nodo, C clave, V valor, V[] anterior) {
        if (nodo == null) return new Nodo<>(clave, valor);

        int cmp = comparador.comparar(clave, nodo.clave);
        if (cmp < 0) {
            nodo.hijoIzquierdo = agregar(nodo.hijoIzquierdo, clave, valor, anterior);
        } else if (cmp > 0) {
            nodo.hijoDerecho = agregar(nodo.hijoDerecho, clave, valor, anterior);
        } else {
            anterior[0] = nodo.valor;
            nodo.valor = valor;
        }
        return nodo;
    }
    /**
     * Elimina un mapeo {clave, valor} del diccionario,
     * si existe. Si no existe, el diccionario queda en
     * el mismo estado.
     * <p>
     * NOTA: Para eliminar nodos interiores, se utiliza
     * el sucesor inmediato.
     *
     * @param clave Clave a eliminar.
     * @return el valor eliminado. Si no se eliminó
     * un valor, devuelve null.
     */
    public V eliminar(C clave) {
        V[] eliminado = (V[]) new Object[1];
        raiz = eliminar(raiz, clave, eliminado);
        if (eliminado[0] != null) cantidadDatos--;
        return eliminado[0];
    }

    private Nodo<C, V> eliminar(Nodo<C, V> nodo, C clave, V[] eliminado) {
        if (nodo == null) return null;

        int cmp = comparador.comparar(clave, nodo.clave);
        if (cmp < 0) {
            nodo.hijoIzquierdo = eliminar(nodo.hijoIzquierdo, clave, eliminado);
        } else if (cmp > 0) {
            nodo.hijoDerecho = eliminar(nodo.hijoDerecho, clave, eliminado);
        } else {
            eliminado[0] = nodo.valor;

            if (nodo.hijoIzquierdo == null) return nodo.hijoDerecho;
            if (nodo.hijoDerecho == null) return nodo.hijoIzquierdo;

            Nodo<C, V> sucesor = obtenerSucesorInmediato(nodo.hijoDerecho);
            nodo.clave = sucesor.clave;
            nodo.valor = sucesor.valor;
            V[] borrado = (V[]) new Object[1];
            nodo.hijoDerecho = eliminar(nodo.hijoDerecho, sucesor.clave, borrado);
        }

        return nodo;
    }

    /**
     * Obtiene un mapeo {clave, valor} del diccionario,
     * si existe.
     *
     * @param clave Clave a buscar.
     * @return el valor buscado. Si no existe, devuelve
     * null.
     */
    public V obtenerValor(C clave) {
        Nodo<C, V> actual = raiz;
        while (actual != null) {
            int comparacion = comparador.comparar(clave, actual.clave);
            if (comparacion == 0) return actual.valor;
            actual = comparacion < 0 ? actual.hijoIzquierdo : actual.hijoDerecho;
        }
        return null;
    }

    /**
     * Devuelve el recorrido inorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> inorder() {
        Lista<Tupla<C, V>> resultado = new Lista<>();
        inorder(raiz, resultado);
        return resultado;
    }

    private void inorder(Nodo<C, V> nodo, Lista<Tupla<C, V>> resultado) {
        if (nodo != null) {
            inorder(nodo.hijoIzquierdo, resultado);
            resultado.agregar(new Tupla<>(nodo.clave, nodo.valor));
            inorder(nodo.hijoDerecho, resultado);
        }
    }

    /**
     * Devuelve el recorrido preorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> preorder() {
        Lista<Tupla<C, V>> resultado = new Lista<>();
        preorder(raiz, resultado);
        return resultado;
    }

    private void preorder(Nodo<C, V> nodo, Lista<Tupla<C, V>> resultado) {
        if (nodo != null) {
            resultado.agregar(new Tupla<>(nodo.clave, nodo.valor));
            preorder(nodo.hijoIzquierdo, resultado);
            preorder(nodo.hijoDerecho, resultado);
        }
    }

    /**
     * Devuelve el recorrido postorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> postorder() {
        Lista<Tupla<C, V>> resultado = new Lista<>();
        postorder(raiz, resultado);
        return resultado;
    }

    private void postorder(Nodo<C, V> nodo, Lista<Tupla<C, V>> resultado) {
        if (nodo != null) {
            postorder(nodo.hijoIzquierdo, resultado);
            postorder(nodo.hijoDerecho, resultado);
            resultado.agregar(new Tupla<>(nodo.clave, nodo.valor));
        }
    }

    /**
     * Devuelve el recorrido en ancho del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> ancho() {
        Lista<Tupla<C, V>> resultado = new Lista<>();
        if (raiz == null) return resultado;

        Cola<Nodo<C, V>> cola = new Cola<>();
        cola.agregar(raiz);

        while (!cola.vacio()) {
            Nodo<C, V> actual = cola.eliminar();
            resultado.agregar(new Tupla<>(actual.clave, actual.valor));

            if (actual.hijoIzquierdo != null) {
                cola.agregar(actual.hijoIzquierdo);
            }

            if (actual.hijoDerecho != null) {
                cola.agregar(actual.hijoDerecho);
            }
        }

        return resultado;
    }

    /**
     * Obtiene el tamaño del diccionario.
     *
     * @return el tamaño del diccionario.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si el diccionario está vacío.
     *
     * @return true si el diccionario está vacío.
     */
    public boolean vacio() {
        return cantidadDatos == 0;
    }
}
