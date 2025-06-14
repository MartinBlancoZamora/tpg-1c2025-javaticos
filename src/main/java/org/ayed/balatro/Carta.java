package org.ayed.balatro;


public class Carta {

    /**
     * Enumeración de los palos posibles en una baraja francesa.
     */
    public enum Palo {
        TREBOLES, DIAMANTES, CORAZONES, PICAS
    }

    private final int valor;
    private final Palo palo;

    /**
     * Crea una carta con un valor y un palo determinados.
     *
     * @param valor Valor numérico de la carta (1 = As, 11 = J, 12 = Q, 13 = K).
     *              Debe estar entre 1 y 13.
     * @param palo  Palo de la carta. No puede ser {@code null}.
     * @throws IllegalArgumentException si el valor está fuera de rango o el palo es nulo.
     */
    public Carta(int valor, Palo palo) {
        if (valor < 1 || valor > 13){
            throw new IllegalArgumentException("Numero de carta invalido: " + valor);
        }
        if (palo == null){
            throw new IllegalArgumentException("Palo no puede ser nulo");
        }

        this.valor = valor;
        this.palo = palo;
    }

    /**
     * Obtiene el valor de la carta.
     * @return El valor de la carta.
     */
    public int obtenerValor() {
        return valor;
    }

    /**
     * Obtiene el Palo de la carta.
     * @return El Palo de la carta.
     */
    public Palo obtenerPalo() {
        return palo;
    }

    /**
     * Devuelve una representación en texto de la carta, incluyendo su nombre
     * (As, 2–10, J, Q, K) y su palo en minúsculas.
     *
     * @return Representación textual de la carta.
     */
    @Override
    public String toString() {
        String nombre;
        switch (valor) {
            case 1:  nombre = "As"; break;
            case 11: nombre = "J"; break;
            case 12: nombre = "Q"; break;
            case 13: nombre = "K"; break;
            default: nombre = String.valueOf(valor); break;
        }
        return nombre + " de " + palo.name().toLowerCase();
    }
}
