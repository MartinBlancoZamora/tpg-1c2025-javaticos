package org.ayed.tda.sinergia;

import org.ayed.balatro.Carta;
import org.ayed.balatro.Carta.Palo;
import org.ayed.tda.lista.Lista;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class sinergiaTest {

    @Test
    public void testSinergiaManoBasica() {
        Lista<Carta> mano = new Lista<>();
        Carta c1 = new Carta(1, Palo.CORAZONES);  // As = 14
        Carta c2 = new Carta(1, Palo.PICAS);      // As = 14
        Carta c3 = new Carta(13, Palo.CORAZONES); // K = 13

        mano.agregar(c1);
        mano.agregar(c2);
        mano.agregar(c3);

        Sinergia sinergia = new Sinergia(new Carta[]{c1, c2, c3});
        int puntaje = sinergia.puntajeMano(mano);

        assertTrue(puntaje > 0, "El puntaje debe ser positivo");
    }

    @Test
    public void testObtenerSinergia() {
        Carta c1 = new Carta(10, Palo.TREBOLES);
        Carta c2 = new Carta(10, Palo.DIAMANTES);

        Sinergia sinergia = new Sinergia(new Carta[]{c1, c2});
        int s = sinergia.obtenerSinergia(c1, c2);

        assertTrue(s >= 15, "Debe tener al menos +15 de sinergia por mismo valor");
    }

    @Test
    public void sinergiaEntreMismoValor() {
        // Armo una mano de cartas
        Carta c1 = new Carta(5, Palo.CORAZONES);  // misma valor que c2
        Carta c2 = new Carta(5, Palo.DIAMANTES);  // misma valor que c1

        Lista<Carta> mano = new Lista<>();
        mano.agregar(c1);
        mano.agregar(c2);

        Sinergia sinergia = new Sinergia(new Carta[]{c1, c2});
        int puntaje = sinergia.calcularSinergiaEntre(c1, c2);

        /* Debe estar entre 27 y 32 porque solo tienen mismo valor ya que la sinergia se calcula: 
            
            Mismo valor → + 15
            Distinto palo → + 0
            Diferencia absoluta: 0 → + 12 - (5 - 5)
            Random entre 0 y 5
            Total sinergia: 15 + 12 + [0–5] = 27 a 32
        
         */
        assertTrue(puntaje >= 27 && puntaje <= 32, "El puntaje esperado está entre 27 y 32, pero fue: " + puntaje);
    }

}
