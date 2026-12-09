import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Programa principal: muestra un menú en consola para ejecutar cada
 * ejercicio de recursividad con los valores que ingresa el usuario.
 * El menú se repite hasta que el usuario elige la opción 0 (Salir).
 *
 * @author Sebastián Verdugo Bermúdez
 */
public class App {

    /**
     * Muestra el menú, lee con Keyboard la opción y los datos del ejercicio,
     * lo ejecuta y muestra el resultado. Se repite hasta que el usuario elige
     * la opción 0. Si ocurre un error, se muestra un mensaje y el menú sigue.
     *
     * @param args argumentos de la línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("===== EJERCICIOS DE RECURSIVIDAD =====");
            System.out.println("1. Sumar los elementos de un arreglo");
            System.out.println("2. Imprimir un arreglo");
            System.out.println("3. Convertir decimal a binario");
            System.out.println("4. Calcular MCD");
            System.out.println("5. Calcular Ackermann");
            System.out.println("6. Calcular número de Catalan");
            System.out.println("7. Elevar a una potencia");
            System.out.println("8. Búsqueda binaria");
            System.out.println("9. Sumar los elementos de una lista");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            // Keyboard.readInt() devuelve Integer.MIN_VALUE si lo escrito no es un entero;
            // ese valor cae en el default del switch como opción no válida
            opcion = Keyboard.readInt();

            try {
                // Las opciones 1, 2, 8 y 9 leen varios números en una sola línea
                int[] numeros = new int[0];
                if (opcion == 1 || opcion == 2 || opcion == 8 || opcion == 9) {
                    System.out.print("Ingresa los números separados por espacios o comas: ");
                    String linea = Keyboard.readLine();
                    if (linea != null && !linea.trim().isEmpty()) {
                        String[] partes = linea.trim().split("[,\\s]+");
                        numeros = new int[partes.length];
                        for (int i = 0; i < partes.length; i++) {
                            // Lanza NumberFormatException si una parte no es un entero
                            numeros[i] = Integer.parseInt(partes[i]);
                        }
                    }
                }

                switch (opcion) {
                    case 1:
                        System.out.println("La suma del arreglo es: " + EjerciciosRecursividad.sumarArreglo(numeros));
                        break;
                    case 2:
                        System.out.print("Arreglo: ");
                        EjerciciosRecursividad.imprimirArreglo(numeros);
                        break;
                    case 3: {
                        System.out.print("Número decimal: ");
                        int decimal = Keyboard.readInt();
                        if (decimal == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        System.out.println(decimal + " en binario es: " + EjerciciosRecursividad.convertirDecimalABinario(decimal));
                        break;
                    }
                    case 4: {
                        System.out.print("Primer número: ");
                        int numero1 = Keyboard.readInt();
                        System.out.print("Segundo número: ");
                        int numero2 = Keyboard.readInt();
                        if (numero1 == Integer.MIN_VALUE || numero2 == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        System.out.println("El MCD de " + numero1 + " y " + numero2 + " es: " + EjerciciosRecursividad.calcularMCD(numero1, numero2));
                        break;
                    }
                    case 5: {
                        System.out.print("Valor de m: ");
                        int m = Keyboard.readInt();
                        System.out.print("Valor de n: ");
                        int n = Keyboard.readInt();
                        if (m == Integer.MIN_VALUE || n == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        System.out.println("A(" + m + ", " + n + ") = " + EjerciciosRecursividad.calcularAckermann(m, n));
                        break;
                    }
                    case 6: {
                        System.out.print("Valor de n (0 a 33): ");
                        int n = Keyboard.readInt();
                        if (n == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        System.out.println("El número de Catalan para n=" + n + " es: " + EjerciciosRecursividad.calcularNumeroCatalan(n));
                        break;
                    }
                    case 7: {
                        System.out.print("Base: ");
                        int base = Keyboard.readInt();
                        System.out.print("Exponente: ");
                        int exponente = Keyboard.readInt();
                        if (base == Integer.MIN_VALUE || exponente == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        System.out.println(base + "^" + exponente + " = " + EjerciciosRecursividad.elevarAPotencia(base, exponente));
                        break;
                    }
                    case 8: {
                        // La búsqueda binaria necesita el arreglo ordenado
                        Arrays.sort(numeros);
                        System.out.print("Arreglo ordenado: ");
                        EjerciciosRecursividad.imprimirArreglo(numeros);
                        System.out.print("Número a buscar: ");
                        int objetivo = Keyboard.readInt();
                        if (objetivo == Integer.MIN_VALUE) {
                            throw new NumberFormatException();
                        }
                        int posicion = EjerciciosRecursividad.busquedaBinaria(numeros, objetivo);
                        if (posicion != -1) {
                            System.out.println("El número " + objetivo + " está en la posición: " + posicion);
                        } else {
                            System.out.println("El número " + objetivo + " no se encuentra en el arreglo");
                        }
                        break;
                    }
                    case 9: {
                        List<Integer> lista = new ArrayList<>();
                        for (int numero : numeros) {
                            lista.add(numero);
                        }
                        System.out.println("La suma de la lista es: " + EjerciciosRecursividad.sumarLista(lista));
                        break;
                    }
                    case 0:
                        System.out.println("Fin del programa.");
                        break;
                    default:
                        System.out.println("Error: opción no válida, elige un número del 0 al 9");
                }
            } catch (NumberFormatException e) {
                // Va antes que IllegalArgumentException porque es una subclase de ella
                System.out.println("Error: debes escribir números enteros válidos");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (StackOverflowError e) {
                System.out.println("Error: los valores son demasiado grandes y la recursión desbordó la pila");
            }
            System.out.println();
        } while (opcion != 0);
    }
}
