package org.ayed.tda.numeroGrande;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NumeroGrandeTest {
    private NumeroGrande n1;
    private NumeroGrande n2;

    @Test
    void Numero_grande_constructor() {
        assertDoesNotThrow(() -> new NumeroGrande("123456789123456789123456789"));
    }

    @Test
    void Numero_grande_como_string() {
        n1 = new NumeroGrande("123456789123456789123456789");
        assertEquals("123456789123456789123456789", n1.toString());
    }

    @Test
    void Numero_grande_agregar_digito() {
        n1 = new NumeroGrande("123456789123456789123456789");
        n1.agregarDigito('0', 9);
        assertEquals("1234567890123456789123456789", n1.toString());
    }

    @Test
    void Numero_grande_modificar_digito() {
        n1 = new NumeroGrande("123456789123456789123456789");
        n1.modificarDigito('0', 9);
        assertEquals("123456789023456789123456789", n1.toString());
    }

    @Test
    void Numero_grande_eliminar_digito() {
        n1 = new NumeroGrande("123456789123456789123456789");
        n1.eliminarDigito(9);
        assertEquals("12345678923456789123456789", n1.toString());
    }

    @Test
    void Numero_grande_suma() {
        n1 = new NumeroGrande("999999999999999999999999999");
        n2 = new NumeroGrande("1");
        assertEquals("1000000000000000000000000000", n1.sumar(n2).toString());

        n1 = new NumeroGrande("123456789123456789123456789");
        n2 = new NumeroGrande("987654321987654321987654321");
        assertEquals("1111111111111111111111111110", n1.sumar(n2).toString());
    }

    @Test
    void Numero_grande_resta() {
        n1 = new NumeroGrande("1000000000000000000000000000");
        n2 = new NumeroGrande("1");
        assertEquals("999999999999999999999999999", n1.restar(n2).toString());

        n1 = new NumeroGrande("987654321987654321987654321");
        n2 = new NumeroGrande("123456789123456789123456789");
        assertEquals("864197532864197532864197532", n1.restar(n2).toString());
    }

    @Test
    void Numero_grande_multiplicacion() {
        n1 = new NumeroGrande("123456789123456789123456789");
        n2 = new NumeroGrande("2");
        assertEquals("246913578246913578246913578", n1.multiplicar(n2).toString());

        n1 = new NumeroGrande("999999999999999999999999");
        n2 = new NumeroGrande("999999999999999999999999");
        assertEquals("999999999999999999999998000000000000000000000001",
                n1.multiplicar(n2).toString());

        n1 = new NumeroGrande("123456789123456789123456789");
        n2 = new NumeroGrande("0");
        assertEquals("0", n1.multiplicar(n2).toString());
    }

    @Test
    void Numero_grande_division() {
        n1 = new NumeroGrande("1000000000000000000000000000");
        n2 = new NumeroGrande("2");
        assertEquals("500000000000000000000000000", n1.dividir(n2).toString());

        n1 = new NumeroGrande("987654321987654321987654321");
        n2 = new NumeroGrande("123456789123456789123456789");
        assertEquals("8", n1.dividir(n2).toString());

        n1 = new NumeroGrande("1000000000000000000000000000");
        n2 = new NumeroGrande("0");
        assertThrows(ExcepcionNumeroGrande.class, () -> n1.dividir(n2));
    }

    @Test
    void Numero_grande_resto() {
        n1 = new NumeroGrande("1000000000000000000000000001");
        n2 = new NumeroGrande("1000000000000000000000000000");
        assertEquals("1", n1.resto(n2).toString());

        n1 = new NumeroGrande("987654321987654321987654321");
        n2 = new NumeroGrande("123456789123456789123456789");
        assertEquals("9000000009000000009", n1.resto(n2).toString());

        n1 = new NumeroGrande("1000000000000000000000000000");
        n2 = new NumeroGrande("0");
        assertThrows(ExcepcionNumeroGrande.class, () -> n1.resto(n2));
    }
}
