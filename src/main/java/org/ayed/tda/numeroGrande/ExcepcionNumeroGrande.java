package org.ayed.tda.numeroGrande;

public class ExcepcionNumeroGrande extends RuntimeException {
    /**
     * Constructor de ExcepcionNumeroGrande.
     * Esta clase es para el uso exclusivo de NumeroGrande.
     *
     * @param mensaje Mensaje de error.
     * @see NumeroGrande
     */
    public ExcepcionNumeroGrande(String mensaje) {
        super(mensaje);
    }
}
