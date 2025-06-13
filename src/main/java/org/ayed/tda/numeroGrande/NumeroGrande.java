package org.ayed.tda.numeroGrande;

import org.ayed.tda.vector.VectorEstatico;

/**
 * Representa un número grande usando un vector estático de hasta 50 dígitos
 * decimales. Soporta operaciones aritméticas básicas: suma, resta,
 * multiplicación, división y módulo.
 */
public class NumeroGrande {

    private VectorEstatico<Byte> datos;

    /**
     * Constructor por defecto. Inicializa el número como vacío.
     */
    public NumeroGrande() {
        this.datos = new VectorEstatico<Byte>(50);

    }

    /**
     * Constructor que crea un número con un solo dígito.
     *
     * @param valor Dígito inicial (entre 0 y 9).
     * @throws ExcepcionNumeroGrande si el dígito no está en el rango válido.
     */
    public NumeroGrande(byte valor) {
        this.datos = new VectorEstatico<Byte>(50);
        if (valor < 0 || valor > 9) {
            throw new ExcepcionNumeroGrande("El digito debe estar entre 0 y 9");
        }
        this.agregar(valor);
    }

    /**
     * Constructor por copia.
     *
     * @param numeroGrande Número a copiar.
     */
    public NumeroGrande(NumeroGrande numeroGrande) {
        this.datos = new VectorEstatico<Byte>(numeroGrande.datos.tamanioMaximo());

        for (int i = 0; i < this.datos.tamanioMaximo(); i++) {
            this.agregar((byte) numeroGrande.obtenerDato(i));
        }
    }

    /**
     * Constructor.
     *
     * @param numero Representación del número como string.
     */
    public NumeroGrande(String numero) {
        this.datos = new VectorEstatico<Byte>(50);

        if (numero == null || numero.isEmpty()) {
            throw new ExcepcionNumeroGrande("El numero no puede ser nulo ni vacio");
        }

        if (numero.length() > 50) {
            throw new ExcepcionNumeroGrande("El numero excede los 50 digitos permitidos");
        }
        /*
        int cerosQueFaltan = 50 - numero.length();

        for (int i = 0; i < cerosQueFaltan; i++) {
            this.datos.agregar((byte) 0);

        }
         */

        for (int i = 0; i < numero.length(); i++) {
            char num = numero.charAt(i);
            if (num < '0' || num > '9') {
                throw new ExcepcionNumeroGrande("El numero contiene caracteres no validos");
            }

            byte valor = (byte) (num - '0');
            this.agregar(valor);
        }

    }

    /**
     * Agrega un dígito al final del número.
     *
     * @param valor Dígito a agregar (entre 0 y 9).
     * @throws ExcepcionNumeroGrande si el dígito no es válido.
     */
    public void agregar(byte valor) {
        if (valor < 0 || valor > 9) {
            throw new ExcepcionNumeroGrande("El digito debe estar entre 0 y 9");
        }
        this.datos.agregar(valor);

    }

    /**
     * Agrega el dígito en el índice indicado.
     *
     * @param digito Dígito a agregar.
     * @param indice Índice a agregar.
     */
    public void agregarDigito(char digito, int indice) {
        if (digito < '0' || digito > '9') {
            throw new ExcepcionNumeroGrande("El dígito debe estar entre 0 y 9");
        }
        if (indice < 0 || indice > 49) {
            throw new ExcepcionNumeroGrande("El indice debe estar entre 0 y 49");
        }

        byte valor = (byte) (digito - '0');

        this.datos.agregar(valor, indice);

    }

    /**
     * Modifica el dígito en el índice indicado.
     *
     * @param digito Dígito a modificar.
     * @param indice Índice a modificar.
     */
    public void modificarDigito(char digito, int indice) {
        if (digito < '0' || digito > '9') {
            throw new ExcepcionNumeroGrande("El dígito debe estar entre 0 y 9");
        }
        if (indice < 0 || indice >= 50) {
            throw new ExcepcionNumeroGrande("El indice debe estar entre 0 y 49");
        }

        byte valor = (byte) (digito - '0');

        this.datos.modificarDato(valor, indice);

    }

    /**
     * Modifica un dígito en una posición específica.
     *
     * @param dato Valor entre 0 y 9.
     * @param indice Posición a modificar.
     */
    public void modificarDato(byte dato, int indice) {
        if (indice < 0 || indice >= 50) {
            throw new ExcepcionNumeroGrande("El índice debe estar entre 0 y 49");
        }
        this.datos.modificarDato(dato, indice);
    }

    /**
     * Elimina un dígito del número.
     *
     * @param indice Índice del dígito a eliminar.
     * @throws ExcepcionNumeroGrande si el índice está fuera de rango.
     */
    public void eliminar(int indice) {
        if (indice < 0 || indice >= 50) {
            throw new ExcepcionNumeroGrande("El índice debe estar entre 0 y 49");
        }
        this.datos.eliminar(indice);
    }

    /**
     * Elimina el dígito en el índice indicado.
     *
     * @param indice Índice a eliminar.
     */
    public void eliminarDigito(int indice) {
        this.datos.eliminar(indice);
    }

    /**
     * Elimina un dígito en el índice dado.
     *
     * @param indice Posición del dígito a eliminar.
     */
    public byte obtenerDato(int indice) {
        return this.datos.dato(indice);
    }

    /**
     * Suma este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la suma.
     */
    public NumeroGrande sumar(NumeroGrande n2) {
        NumeroGrande resultado = new NumeroGrande();
        int carry = 0;

        int i = this.datos.tamanio() - 1;
        int j = n2.datos.tamanio() - 1;

        while (i >= 0 || j >= 0 || carry > 0) {
            int digito_1 = 0;
            if (i >= 0) {
                digito_1 = this.obtenerDato(i);
            }

            int digito_2 = 0;
            if (j >= 0) {
                digito_2 = n2.obtenerDato(j);
            }

            int suma = digito_1 + digito_2 + carry;
            byte digito = (byte) (suma % 10);
            carry = suma / 10;

            if (resultado.datos.tamanio() >= 50) {
                throw new ExcepcionNumeroGrande("Resultado excede los 50 digitos permitidos");
            }

            resultado.datos.agregar(digito, 0);
            i--;
            j--;
        }

        return resultado;
    }

    /**
     * Resta este número con otro.
     *
     * @param n2 Otro número (sustraendo).
     * @return el resultado de la resta.
     */
    public NumeroGrande restar(NumeroGrande n2) {
        if (!this.esMayorOIgual(n2)) {
            throw new ExcepcionNumeroGrande("Error: El resultado es negativo");
        }

        NumeroGrande resultado = new NumeroGrande();
        int prestamo = 0;

        int i = this.datos.tamanio() - 1;
        int j = n2.datos.tamanio() - 1;

        while (i >= 0) {
            int digito1 = this.obtenerDato(i);
            int digito2 = 0;
            if (j >= 0) {
                digito2 = n2.obtenerDato(j);
            }

            int resta = digito1 - digito2 - prestamo;

            if (resta < 0) {
                resta += 10;
                prestamo = 1;
            } else {
                prestamo = 0;
            }

            resultado.datos.agregar((byte) resta, 0);

            i--;
            j--;
        }

        return resultado;
    }

    /**
     * Multiplica este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la multiplicación.
     */
    public NumeroGrande multiplicar(NumeroGrande n2) {
        int tamanioThis = this.tamanio();
        int tamanioN2 = n2.tamanio();

        // arreglo temporal para almacenar la multiplicacion completa
        int[] temp = new int[tamanioThis + tamanioN2];

        for (int i = 0; i < temp.length; i++) {
            temp[i] = 0;
        }

        for (int i = tamanioThis - 1; i >= 0; i--) {
            int carry = 0;
            int a = this.obtenerDato(i);

            for (int j = tamanioN2 - 1; j >= 0; j--) {
                int b = n2.obtenerDato(j);

                int suma = temp[i + j + 1] + a * b + carry;
                temp[i + j + 1] = suma % 10;
                carry = suma / 10;
            }

            temp[i] += carry;
        }

        NumeroGrande resultado = new NumeroGrande();

        for (int i = 0; i < temp.length; i++) {
            resultado.agregar((byte) temp[i]);
        }

        return resultado;
    }

    /**
     * Divide este número (dividendo) con otro.
     *
     * @param divisor Otro número (divisor).
     * @return el resultado de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande dividir(NumeroGrande divisor) {
        if (divisor.esCero()) {
            throw new ExcepcionNumeroGrande("División por cero.");
        }

        NumeroGrande cociente = new NumeroGrande();
        NumeroGrande actual = new NumeroGrande();
        boolean comenzoCociente = false;

        for (int i = 0; i < this.tamanio(); i++) {
            actual.datos.agregar(this.obtenerDato(i));
            quitarCerosIzquierda(actual);

            byte digito = 0;
            while (!actual.menorQue(divisor)) {
                actual = actual.restar(divisor);
                digito++;
            }

            if (digito != 0 || comenzoCociente || i == this.tamanio() - 1) {
                cociente.datos.agregar(digito);
                comenzoCociente = true;
            }
        }

        return cociente;
    }

    /**
     * Obtiene el resto de dividir este número (dividendo) con otro.
     *
     * @param n2 Otro número (divisor).
     * @return el resto de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande resto(NumeroGrande n2) {
        if (n2.esCero()) {
            throw new ExcepcionNumeroGrande("Error: no se puede dividir por cero");
        }
        NumeroGrande temporal = new NumeroGrande();
        for (int i = 0; i < this.tamanio(); i++) {
            temporal.agregar(this.obtenerDato(i));
        }
        while (temporal.esMayorOIgual(n2)) {
            temporal = temporal.restar(n2);
        }

        return temporal;
    }

    /**
     * Verifica si el número es cero.
     *
     * @return true si todos los dígitos son cero.
     */
    public boolean esCero() {
        boolean esCero = true;
        for (int i = 0; i < this.datos.tamanio(); i++) {
            if (this.obtenerDato(i) != 0) {
                esCero = false;
            }
        }

        return esCero;
    }

    /**
     * Devuelve la cantidad de dígitos del número.
     *
     * @return Tamaño del número.
     */
    public int tamanio() {
        return this.datos.tamanio();
    }

    /**
     * Compara este número con otro {@code NumeroGrande} para determinar si es
     * mayor o igual que el otro.
     *
     * La comparación ignora ceros a la izquierda en ambos números y compara
     * primero por cantidad de dígitos significativos. Si tienen la misma
     * cantidad, se comparan dígito a dígito.
     *
     * @param otro el otro {@code NumeroGrande} a comparar.
     * @return {@code true} si este número es mayor o igual al otro,
     * {@code false} en caso contrario.
     */
    public boolean esMayorOIgual(NumeroGrande otro) {
        int thisPrimer = this.indicePrimerDigitoSignificativo();
        int otroPrimer = otro.indicePrimerDigitoSignificativo();

        int thisLong = this.tamanio() - thisPrimer;
        int otroLong = otro.tamanio() - otroPrimer;

        if (thisLong > otroLong) {
            return true;
        }
        if (thisLong < otroLong) {
            return false;
        }

        // Misma cantidad de digitos significativos
        for (int i = 0; i < thisLong; i++) {
            byte a = this.obtenerDato(thisPrimer + i);
            byte b = otro.obtenerDato(otroPrimer + i);
            if (a > b) {
                return true;
            }
            if (a < b) {
                return false;
            }
        }

        return true; // Son iguales
    }

    /**
     * Devuelve el índice del primer dígito distinto de cero en el número,
     * ignorando ceros a la izquierda. Si todos los dígitos son cero, devuelve
     * el último índice posible del número.
     *
     * @return índice del primer dígito significativo distinto de cero, o el
     * último índice si el número es cero.
     */
    private int indicePrimerDigitoSignificativo() {
        for (int i = 0; i < this.datos.tamanio() - 1; i++) {
            if (this.obtenerDato(i) != 0) {
                return i;
            }
        }
        return this.datos.tamanioMaximo() - 1;
    }

    /**
     * Convierte el número a una representación en cadena sin ceros a la
     * izquierda.
     *
     * @return Cadena que representa el número. Si el número es cero, retorna
     * "0".
     */
    public String toString() {
        String resultado = "";
        boolean encontradoValorNoCero = false;

        for (int i = 0; i < this.datos.tamanio(); i++) {
            if (this.obtenerDato(i) != 0 || encontradoValorNoCero) {
                resultado += this.obtenerDato(i);
                encontradoValorNoCero = true;
            }
        }
        if (!encontradoValorNoCero) {
            return "0";
        }
        return resultado;
    }

    /**
     * Quita ceros a la izquierda de un número.
     *
     * @param numero Número del que se eliminarán ceros a la izquierda.
     */
    private void quitarCerosIzquierda(NumeroGrande n) {
        while (n.tamanio() > 1 && n.obtenerDato(0) == 0) {
            n.datos.eliminar(0);
        }
    }

    /**
     * Compara si este número es menor que otro.
     *
     * @param otro Otro número.
     * @return true si es menor.
     */
    public boolean menorQue(NumeroGrande otro) {
        this.quitarCerosIzquierda(this);
        this.quitarCerosIzquierda(otro);

        if (this.tamanio() != otro.tamanio()) {
            return this.tamanio() < otro.tamanio();
        }

        for (int i = 0; i < this.tamanio(); i++) {
            byte d1 = this.obtenerDato(i);
            byte d2 = otro.obtenerDato(i);
            if (d1 < d2) {
                return true;
            }
            if (d1 > d2) {
                return false;
            }
        }

        return false;
    }

}
