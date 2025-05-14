package org.ayed.tda.numeroGrande;

public class NumeroGrande {
    /**
     * Constructor.
     *
     * @param numero Representación del número como string.
     */
    public NumeroGrande(String numero) {
        // Implementar.
    }

    /**
     * Agrega el dígito en el índice indicado.
     *
     * @param digito Dígito a agregar.
     * @param indice Índice a agregar.
     */
    public void agregarDigito(char digito, int indice) {
        // Implementar.
    }

    /**
     * Modifica el dígito en el índice indicado.
     *
     * @param digito Dígito a modificar.
     * @param indice Índice a modificar.
     */
    public void modificarDigito(char digito, int indice) {
        // Implementar.
    }

    /**
     * Elimina el dígito en el índice indicado.
     *
     * @param indice Índice a eliminar.
     */
    public void eliminarDigito(int indice) {
        // Implementar.
    }

    /**
     * Suma este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la suma.
     */
    public NumeroGrande sumar(NumeroGrande n2) {
        // Implementar.
        return new NumeroGrande("0");
    }

    /**
     * Resta este número con otro.
     *
     * @param n2 Otro número (sustraendo).
     * @return el resultado de la resta.
     */
    public NumeroGrande restar(NumeroGrande n2) {
        // Implementar.
        return new NumeroGrande("0");
    }

    /**
     * Multiplica este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la multiplicación.
     */
    public NumeroGrande multiplicar(NumeroGrande n2) {
        // Implementar.
        return new NumeroGrande("0");
    }

    /**
     * Divide este número (dividendo) con otro.
     *
     * @param n2 Otro número (divisor).
     * @return el resultado de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande dividir(NumeroGrande n2) {
        // Implementar.
        return new NumeroGrande("0");
    }

    /**
     * Obtiene el resto de dividir este
     * número (dividendo) con otro.
     *
     * @param n2 Otro número (divisor).
     * @return el resto de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande resto(NumeroGrande n2) {
        // Implementar.
        return new NumeroGrande("0");
    }
}
