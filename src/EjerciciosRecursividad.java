import java.util.List;

/**
 * Ejercicios clásicos resueltos con recursividad.
 * Cada ejercicio tiene un método público que valida los datos y un método
 * auxiliar privado que hace la recursión con los parámetros internos
 * (posición, inicio, fin...), para que quien lo use no tenga que enviarlos.
 *
 * @author Sebastián Verdugo Bermúdez
 */
public class EjerciciosRecursividad {

    /**
     * Suma todos los elementos de un arreglo.
     * Fórmula: S(i) = numeros[i] + S(i - 1), con S(-1) = 0.
     *
     * @param numeros arreglo de enteros a sumar
     * @return la suma de todos los elementos (0 si está vacío)
     * @throws IllegalArgumentException si el arreglo es nulo
     */
    public static int sumarArreglo(int[] numeros) {
        if(numeros == null) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo");
        }
        // Se empieza desde el último elemento
        return sumarArreglo(numeros, numeros.length - 1);
    }

    /**
     * Suma recursivamente los elementos desde la posición dada hasta el índice 0.
     *
     * @param numeros  arreglo de enteros a sumar
     * @param posicion índice del elemento actual
     * @return la suma de los elementos de 0 a posicion
     */
    private static int sumarArreglo(int[] numeros, int posicion) {
        // Caso base: ya no quedan elementos por sumar
        if(posicion < 0) {
            return 0;
        }
        // Caso recursivo: elemento actual + suma de los anteriores
        return numeros[posicion] + sumarArreglo(numeros, posicion - 1);
    }

    /**
     * Imprime en consola los elementos de un arreglo con el formato [a, b, c].
     *
     * @param numeros arreglo a imprimir
     * @throws IllegalArgumentException si el arreglo es nulo
     */
    public static void imprimirArreglo(int[] numeros) {
        if(numeros == null) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo");
        }
        System.out.print("[");
        imprimirArreglo(numeros, 0);
        System.out.println("]");
    }

    /**
     * Imprime recursivamente los elementos desde la posición dada hasta el
     * final, separados por comas.
     *
     * @param numeros  arreglo a imprimir
     * @param posicion índice del elemento actual
     */
    private static void imprimirArreglo(int[] numeros, int posicion) {
        // Caso base: se recorrió todo el arreglo
        if(posicion >= numeros.length) {
            return;
        }
        // Se imprime el elemento actual y una coma si no es el último
        System.out.print(numeros[posicion]);
        if(posicion < numeros.length - 1) {
            System.out.print(", ");
        }
        // Caso recursivo: se imprime el resto del arreglo
        imprimirArreglo(numeros, posicion + 1);
    }

    /**
     * Convierte un número decimal a binario con divisiones sucesivas entre 2.
     * Fórmula: bin(n) = bin(n / 2) + (n % 2).
     * Se agrega un bit de signo al inicio (0 = positivo). Los negativos se
     * representan en complemento a dos: se invierten los bits del positivo
     * (complemento a uno, C1) y se le suma 1.
     * Por ejemplo, -5: 0101 -> C1 = 1010 -> +1 = 1011.
     *
     * @param numero número decimal (positivo, negativo o 0)
     * @return el número en binario con bit de signo
     */
    public static String convertirDecimalABinario(int numero) {
        // El 0 no necesita bit de signo
        if(numero == 0) {
            return "0";
        }
        // Positivo: bit de signo 0 + su binario
        if(numero > 0) {
            return "0" + convertirABinario(numero, false);
        }
        // Negativo, C1: bit de signo invertido (1) + bits del positivo invertidos;
        // se usa long para que -Integer.MIN_VALUE no se desborde
        String complementoUno = "1" + convertirABinario(-(long) numero, true);
        // Complemento a dos: C1 + 1, empezando por el último bit
        return sumarUno(complementoUno, complementoUno.length() - 1);
    }

    /**
     * Convierte recursivamente un número positivo a binario, con la opción de
     * invertir cada bit (complemento a uno).
     *
     * @param numero   número positivo a convertir
     * @param invertir true para invertir cada bit (0 -> 1 y 1 -> 0)
     * @return el número en binario, con los bits invertidos si se pidió
     */
    private static String convertirABinario(long numero, boolean invertir) {
        // Residuo de la división entre 2
        long bit = numero % 2;
        // En C1 se invierte el bit: 0 -> 1 y 1 -> 0
        if(invertir) {
            bit = 1 - bit;
        }
        // Caso base: 0 y 1 son un solo bit
        if(numero < 2) {
            return String.valueOf(bit);
        }
        // Caso recursivo: binario del cociente + el bit actual
        return convertirABinario(numero / 2, invertir) + bit;
    }

    /**
     * Suma 1 a un número binario, de derecha a izquierda y con acarreo.
     *
     * @param bits     número binario al que se le suma 1
     * @param posicion índice del bit actual (se empieza por el último)
     * @return el número binario más 1
     */
    private static String sumarUno(String bits, int posicion) {
        String izquierda = bits.substring(0, posicion);
        String derecha = bits.substring(posicion + 1);
        // Caso base: el bit es 0, se vuelve 1 y ya no hay acarreo
        if(bits.charAt(posicion) == '0') {
            return izquierda + "1" + derecha;
        }
        // Caso recursivo: el bit es 1, se vuelve 0 y el acarreo pasa al bit de la izquierda
        return sumarUno(izquierda + "0" + derecha, posicion - 1);
    }

    /**
     * Calcula el Máximo Común Divisor con el algoritmo de Euclides.
     * Fórmula: mcd(a, 0) = a y mcd(a, b) = mcd(b, a mod b).
     *
     * @param numero1 primer número
     * @param numero2 segundo número
     * @return el máximo común divisor de ambos números, siempre positivo
     *         (o 0 si los dos números son 0)
     */
    public static int calcularMCD(int numero1, int numero2) {
        // Caso base: el MCD de un número y 0 es el propio número
        if(numero2 == 0) {
            return Math.abs(numero1);
        }
        // Caso recursivo: mcd(a, b) = mcd(b, a % b)
        return calcularMCD(numero2, numero1 % numero2);
    }

    /**
     * Calcula la función de Ackermann A(m, n).
     * Fórmula: A(0, n) = n + 1, A(m, 0) = A(m - 1, 1) y
     * A(m, n) = A(m - 1, A(m, n - 1)).
     *
     * @param m valor mayor o igual a 0
     * @param n valor mayor o igual a 0
     * @return el valor de A(m, n)
     * @throws IllegalArgumentException si algún valor es negativo
     */
    public static int calcularAckermann(int m, int n) {
        if(m < 0 || n < 0) {
            throw new IllegalArgumentException("m y n deben ser mayores o iguales a 0");
        }
        return resolverAckermann(m, n);
    }

    /**
     * Resuelve recursivamente A(m, n); los valores ya fueron validados.
     *
     * @param m valor mayor o igual a 0
     * @param n valor mayor o igual a 0
     * @return el valor de A(m, n)
     */
    private static int resolverAckermann(int m, int n) {
        // Caso base: A(0, n) = n + 1
        if(m == 0) {
            return n + 1;
        }
        // A(m, 0) = A(m - 1, 1)
        if(n == 0) {
            return resolverAckermann(m - 1, 1);
        }
        // A(m, n) = A(m - 1, A(m, n - 1)); la llamada interna se resuelve primero
        return resolverAckermann(m - 1, resolverAckermann(m, n - 1));
    }

    /**
     * Calcula el n-ésimo número de Catalan.
     * Fórmula: C(0) = 1 y C(n) = 2(2n - 1) / (n + 1) * C(n - 1).
     *
     * @param n posición en la sucesión, entre 0 y 33
     * @return el número de Catalan de n
     * @throws IllegalArgumentException si n es negativo o mayor que 33
     */
    public static long calcularNumeroCatalan(int n) {
        // Desde C(34) la cuenta ya no cabe en long
        if(n < 0 || n > 33) {
            throw new IllegalArgumentException("n debe estar entre 0 y 33");
        }
        return resolverCatalan(n);
    }

    /**
     * Resuelve recursivamente C(n); el valor ya fue validado.
     *
     * @param n posición en la sucesión, entre 0 y 33
     * @return el número de Catalan de n
     */
    private static long resolverCatalan(int n) {
        // Caso base: C(0) = 1
        if(n == 0) {
            return 1;
        }
        // Se multiplica primero y se divide al final para que la división sea exacta
        return 2L * (2 * n - 1) * resolverCatalan(n - 1) / (n + 1);
    }

    /**
     * Eleva un número a una potencia entera (positiva, negativa o 0).
     * Fórmula: b^0 = 1, b^e = b * b^(e - 1) y b^(-e) = 1 / b^e.
     *
     * @param base      número que se multiplica
     * @param exponente exponente entero
     * @return base elevada a exponente
     * @throws ArithmeticException si la base es 0 y el exponente es negativo
     */
    public static double elevarAPotencia(int base, int exponente) {
        if(exponente < 0) {
            if(base == 0) {
                throw new ArithmeticException("0 elevado a un exponente negativo es una división entre 0");
            }
            // b^(-e) = 1 / b^e; se usa long para que -Integer.MIN_VALUE no se desborde
            return 1.0 / resolverPotencia(base, -(long) exponente);
        }
        return resolverPotencia(base, exponente);
    }

    /**
     * Resuelve recursivamente base^exponente para un exponente no negativo.
     *
     * @param base      número que se multiplica
     * @param exponente exponente mayor o igual a 0
     * @return base elevada a exponente
     */
    private static double resolverPotencia(double base, long exponente) {
        // Caso base: cualquier número elevado a 0 es 1
        if(exponente == 0) {
            return 1;
        }
        // Caso recursivo: b^e = b * b^(e - 1)
        return base * resolverPotencia(base, exponente - 1);
    }

    /**
     * Busca un valor en un arreglo ordenado con búsqueda binaria.
     *
     * @param arreglo  arreglo ordenado de menor a mayor
     * @param objetivo valor que se busca
     * @return la posición del valor, o -1 si no se encuentra
     * @throws IllegalArgumentException si el arreglo es nulo
     */
    public static int busquedaBinaria(int[] arreglo, int objetivo) {
        if(arreglo == null) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo");
        }
        return busquedaBinaria(arreglo, 0, arreglo.length - 1, objetivo);
    }

    /**
     * Busca recursivamente el valor dentro del rango [inicio, fin],
     * descartando la mitad donde no puede estar.
     *
     * @param arreglo  arreglo ordenado de menor a mayor
     * @param inicio   índice inicial del rango de búsqueda
     * @param fin      índice final del rango de búsqueda
     * @param objetivo valor que se busca
     * @return la posición del valor, o -1 si no se encuentra
     */
    private static int busquedaBinaria(int[] arreglo, int inicio, int fin, int objetivo) {
        // Caso base: el rango quedó vacío, el valor no existe
        if(inicio > fin) {
            return -1;
        }
        int medio = (inicio + fin) / 2;
        // Caso base: se encontró el valor
        if(arreglo[medio] == objetivo) {
            return medio;
        }
        // El objetivo es menor: se busca en la mitad izquierda
        if(arreglo[medio] > objetivo) {
            return busquedaBinaria(arreglo, inicio, medio - 1, objetivo);
        }
        // El objetivo es mayor: se busca en la mitad derecha
        return busquedaBinaria(arreglo, medio + 1, fin, objetivo);
    }

    /**
     * Suma todos los elementos de una lista.
     * Fórmula: S(i) = lista.get(i) + S(i - 1), con S(-1) = 0.
     *
     * @param lista lista de enteros a sumar
     * @return la suma de todos los elementos (0 si está vacía)
     * @throws IllegalArgumentException si la lista es nula
     */
    public static int sumarLista(List<Integer> lista) {
        if(lista == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }
        return sumarLista(lista, lista.size() - 1);
    }

    /**
     * Suma recursivamente los elementos desde la posición dada hasta el índice 0.
     *
     * @param lista    lista de enteros a sumar
     * @param posicion índice del elemento actual
     * @return la suma de los elementos de 0 a posicion
     */
    private static int sumarLista(List<Integer> lista, int posicion) {
        // Caso base: ya no quedan elementos por sumar
        if(posicion < 0) {
            return 0;
        }
        // Caso recursivo: elemento actual + suma de los anteriores
        return lista.get(posicion) + sumarLista(lista, posicion - 1);
    }
}
