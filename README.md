# Ejercicios de Recursividad

Implementación en Java de nueve ejercicios clásicos resueltos con recursividad, desarrollada para la materia de Tecnologías de Programación. Cada ejercicio tiene un método público que valida los datos y un método auxiliar privado que se llama a sí mismo hasta llegar a un caso base. El programa principal muestra un menú en consola para elegir el ejercicio e ingresar sus valores, y se repite hasta que el usuario elige salir.

Los ejercicios se eligieron para cubrir los distintos tipos de recursión: lineal (sumas, potencia, conversión a binario y números de Catalan), de cola (impresión, MCD y búsqueda binaria) y anidada (función de Ackermann). Catalan se resolvía al principio con recursión múltiple (la suma de Segner), pero se cambió a una fórmula lineal porque la múltiple recalculaba los mismos valores: 135 llamadas para `C(5)` contra 6.

## Ejecución

Se requiere Java 8 o superior. El proyecto no depende de ningún IDE ni de bibliotecas externas; para compilarlo y ejecutarlo desde una terminal, en la raíz del proyecto:

```
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```

También puede abrirse en cualquier IDE con soporte para Java (VS Code, IntelliJ IDEA, Eclipse, NetBeans), marcando `src` como carpeta de código fuente y ejecutando la clase `App`.

La documentación de las clases puede generarse con `javadoc`. Por defecto solo incluye los métodos públicos; con `-private` también incluye los métodos auxiliares privados:

```
javadoc -encoding UTF-8 -private -d javadoc src/*.java
```

## Uso del programa

Al ejecutarlo se muestra el menú. Se escribe el número de la opción y después los valores que pide el ejercicio. Los ejercicios que trabajan con un arreglo o una lista piden todos los números en una sola línea, separados por espacios o comas.

```
===== EJERCICIOS DE RECURSIVIDAD =====
1. Sumar los elementos de un arreglo
2. Imprimir un arreglo
3. Convertir decimal a binario
4. Calcular MCD
5. Calcular Ackermann
6. Calcular número de Catalan
7. Elevar a una potencia
8. Búsqueda binaria
9. Sumar los elementos de una lista
0. Salir
Elige una opción: 3
Número decimal: -5
-5 en binario es: 1011
```

Resultados con los valores de ejemplo de cada ejercicio:

| Opción | Valores ingresados | Resultado |
|---|---|---|
| 1 | `10 3 4 1 7 8` | `La suma del arreglo es: 33` |
| 2 | `10 3 4 1 7 8` | `Arreglo: [10, 3, 4, 1, 7, 8]` |
| 3 | `134` / `-5` | `134 en binario es: 010000110` / `-5 en binario es: 1011` |
| 4 | `12`, `8` | `El MCD de 12 y 8 es: 4` |
| 5 | `3`, `2` | `A(3, 2) = 29` |
| 6 | `5` | `El número de Catalan para n=5 es: 42` |
| 7 | `2`, `3` / `2`, `-3` | `2^3 = 8.0` / `2^-3 = 0.125` |
| 8 | `1 2 3 4 5 6 7 8 9 10`, buscar `7` | `El número 7 está en la posición: 6` |
| 9 | `1 2 3 4 5` | `La suma de la lista es: 15` |

Si un valor no es válido, el programa muestra un mensaje de error y vuelve al menú, sin terminar:

```
Elige una opción: 5
Valor de m: -1
Valor de n: 2
Error: m y n deben ser mayores o iguales a 0
```

## Ejercicios

Todo método recursivo tiene dos partes: un caso base, que responde sin volver a llamarse y detiene la recursión, y un caso recursivo, que se llama a sí mismo con un problema más pequeño. Cada llamada ocupa un marco en la pila de llamadas hasta que el caso base devuelve un valor; si el caso base nunca se alcanza, la pila se llena y Java lanza `StackOverflowError`.

| # | Ejercicio | Fórmula recursiva | Origen | Tipo | Complejidad |
|---|---|---|---|---|---|
| 1 | Suma de un arreglo | `S(i) = a[i] + S(i-1)`, `S(-1) = 0` | Definición recursiva de la sumatoria | Lineal | O(n) |
| 2 | Impresión de un arreglo | Imprimir `a[i]` y después `imp(i+1)`; termina en `i = n` | Recorrido recursivo | De cola | O(n) |
| 3 | Decimal a binario | `bin(n) = bin(n/2) + (n mod 2)`; negativos en complemento a dos | Divisiones sucesivas entre 2; C1 + 1 | Lineal | O(log n) |
| 4 | Máximo Común Divisor | `mcd(a, b) = mcd(b, a mod b)`, `mcd(a, 0) = a` | Algoritmo de Euclides (*Elementos*, ~300 a. C.) | De cola | O(log min(a, b)) |
| 5 | Función de Ackermann | `A(0,n) = n+1`; `A(m,0) = A(m-1,1)`; `A(m,n) = A(m-1, A(m,n-1))` | Wilhelm Ackermann (1928), versión de Rózsa Péter | Anidada | No primitiva recursiva |
| 6 | Números de Catalan | `C(0) = 1`; `C(n) = 2(2n-1)/(n+1) · C(n-1)` | Cociente de la forma cerrada `(2n)!/((n+1)!·n!)` | Lineal | O(n) |
| 7 | Potencia | `b^0 = 1`; `b^e = b · b^(e-1)`; `b^(-e) = 1 / b^e` | Definición recursiva de la exponenciación | Lineal | O(\|e\|) |
| 8 | Búsqueda binaria | Buscar en la mitad izquierda o derecha según `a[medio]` | Divide y vencerás | De cola | O(log n) |
| 9 | Suma de una lista | `S(i) = lista.get(i) + S(i-1)`, `S(-1) = 0` | Definición recursiva de la sumatoria | Lineal | O(n) |

### Binario de números negativos

Los números se escriben con un bit de signo al inicio: `0` para positivos y `1` para negativos. Los negativos se representan en complemento a dos: se escribe el positivo con su bit de signo, se invierten todos los bits (complemento a uno, C1) y al resultado se le suma 1.

```
+5  = 0101
C1  = 1010
+1  = 1011  = -5

+13 = 01101
C1  = 10010
+1  = 10011 = -13
```

## Decisiones de diseño

### Método público y método auxiliar privado

Cada ejercicio que necesita datos internos para la recursión (una posición, un rango o un indicador) se divide en dos métodos:

- Un método **público** que recibe solo los datos del problema, los valida una vez y hace la primera llamada. Por ejemplo, `sumarArreglo(int[] numeros)`.
- Un método **privado** que hace la recursión y recibe además los parámetros internos. Por ejemplo, `sumarArreglo(int[] numeros, int posicion)`.

Así, quien usa la clase no tiene que saber desde qué posición empezar ni puede enviar una posición equivocada. Cuando los dos métodos reciben parámetros distintos se llaman igual (sobrecarga); cuando reciben los mismos, el privado se llama `resolver...` (por ejemplo, `calcularAckermann` y `resolverAckermann`). `calcularMCD` no necesita método privado porque sus dos parámetros son datos del usuario.

### Separación entre lógica y presentación

Los métodos recursivos están en `EjerciciosRecursividad` y la interacción con el usuario en `App`. Los métodos recursivos reciben sus datos como parámetros y devuelven el resultado, salvo `imprimirArreglo`, cuyo propósito es imprimir: escribe cada elemento en consola con `System.out.print` en lugar de construir un texto.

### Métodos estáticos

`EjerciciosRecursividad` no guarda estado: cada resultado depende únicamente de los parámetros. Por eso todos sus métodos son `static` y se invocan con el nombre de la clase, sin crear objetos.

### Recorrido con índice

Los ejercicios que recorren un arreglo o una lista reciben la posición actual como parámetro del método privado en lugar de crear copias más pequeñas de la colección. Así cada llamada trabaja sobre la misma estructura y solo cambia el índice. Las sumas recorren de la última posición a la primera, con `posicion < 0` como caso base; la impresión recorre de la primera a la última para conservar el orden de los elementos.

### Casos base

El caso base se eligió en cada ejercicio para que corresponda a la definición matemática: la suma vacía vale 0, cualquier número elevado a 0 vale 1, el MCD de un número y 0 es el propio número, y `C(0)` y `A(0, n)` están definidos directamente. En la conversión a binario los casos base son 0 y 1, porque se escriben con un solo bit.

### Validación de entradas

La validación está en el método público, así que se revisa una sola vez y no en cada llamada recursiva:

- `sumarArreglo`, `imprimirArreglo`, `busquedaBinaria` y `sumarLista`: lanzan `IllegalArgumentException` si el arreglo o la lista son `null`.
- `calcularAckermann`: lanza `IllegalArgumentException` si `m` o `n` son negativos.
- `calcularNumeroCatalan`: lanza `IllegalArgumentException` si `n` está fuera del rango de 0 a 33. Desde `C(34)` la multiplicación intermedia ya no cabe en `long`.
- `elevarAPotencia`: lanza `ArithmeticException` si la base es 0 y el exponente es negativo (sería una división entre 0).
- `convertirDecimalABinario` y `calcularMCD` aceptan cualquier `int`, incluidos los negativos.

### Manejo de errores en el menú

`App` lee los datos con la clase `Keyboard` y ejecuta cada opción dentro de un `try`. Si el usuario escribe algo que no es un número, si un método lanza una excepción o si la recursión llena la pila (`StackOverflowError`), el `catch` muestra un mensaje de error y el menú se vuelve a mostrar. El programa solo termina con la opción 0.

### Límites conocidos

- Los resultados de las sumas, el MCD y Ackermann son `int`, así que se desbordan sin aviso si pasan de 2 147 483 647.
- `elevarAPotencia` devuelve `double` para aceptar exponentes negativos; con resultados muy grandes pierde precisión o da `Infinity`, y con exponentes de decenas de miles produce `StackOverflowError`.
- `busquedaBinaria` supone que el arreglo está ordenado; por eso `App` lo ordena con `Arrays.sort` antes de buscar.
- `calcularAckermann` con valores como `A(4, 1)` hace una recursión tan profunda que produce `StackOverflowError`.
- `calcularNumeroCatalan` multiplica primero y divide al final para que la división entera sea exacta; por eso el resultado intermedio es `n + 1` veces mayor que el final y el límite queda en `C(33)`.
- `Keyboard.readInt()` devuelve `Integer.MIN_VALUE` cuando la entrada no es un número, así que ese valor (-2 147 483 648) no se puede ingresar.

## Clases

### App

Punto de entrada del programa. Todo el menú está en el método `main`.

| Método | Acceso | Descripción |
|---|---|---|
| `main(String[] args)` | public static | Muestra el menú en un ciclo `do-while`, lee la opción y los datos con `Keyboard`, invoca el método de `EjerciciosRecursividad` y muestra el resultado o el mensaje de error, hasta que se elige la opción 0 |

### EjerciciosRecursividad

Agrupa los métodos recursivos. Todos son estáticos y no guardan estado.

| Método | Acceso | Descripción |
|---|---|---|
| `sumarArreglo(int[] numeros)` | public static | Suma todos los elementos del arreglo |
| `sumarArreglo(int[] numeros, int posicion)` | private static | Suma recursivamente desde `posicion` hasta el índice 0 |
| `imprimirArreglo(int[] numeros)` | public static | Imprime el arreglo con el formato `[a, b, c]` |
| `imprimirArreglo(int[] numeros, int posicion)` | private static | Imprime recursivamente desde `posicion` hasta el final, separado por comas |
| `convertirDecimalABinario(int numero)` | public static | Binario con bit de signo; los negativos en complemento a dos |
| `convertirABinario(long numero, boolean invertir)` | private static | Binario de un número positivo, con los bits invertidos si `invertir` es `true` (C1) |
| `sumarUno(String bits, int posicion)` | private static | Suma 1 a un número binario, de derecha a izquierda y con acarreo |
| `calcularMCD(int numero1, int numero2)` | public static | Máximo Común Divisor por el algoritmo de Euclides |
| `calcularAckermann(int m, int n)` | public static | Valida `m` y `n` y devuelve `A(m, n)` |
| `resolverAckermann(int m, int n)` | private static | Calcula recursivamente `A(m, n)` |
| `calcularNumeroCatalan(int n)` | public static | Valida `n` (0 a 33) y devuelve el n-ésimo número de Catalan como `long` |
| `resolverCatalan(int n)` | private static | Calcula recursivamente `C(n) = 2(2n-1)/(n+1) · C(n-1)` |
| `elevarAPotencia(int base, int exponente)` | public static | `base` elevada a `exponente` (positivo, negativo o 0) como `double` |
| `resolverPotencia(double base, long exponente)` | private static | Calcula recursivamente `base^exponente` con exponente no negativo |
| `busquedaBinaria(int[] arreglo, int objetivo)` | public static | Índice de `objetivo` en un arreglo ordenado, o -1 si no está |
| `busquedaBinaria(int[] arreglo, int inicio, int fin, int objetivo)` | private static | Busca recursivamente dentro del rango `[inicio, fin]` |
| `sumarLista(List<Integer> lista)` | public static | Suma todos los elementos de la lista |
| `sumarLista(List<Integer> lista, int posicion)` | private static | Suma recursivamente desde `posicion` hasta el índice 0 |

### Keyboard

Clase de Lewis y Loftus para leer datos del teclado. `App` usa `readInt()` para los números y `readLine()` para los arreglos y listas.

## Autores

- Sebastián Verdugo Bermúdez ([Sebastian1247](https://github.com/Sebastian1247))

Tecnologías de Programación, Maestría en Ciencias de la Computación, 1er semestre. [Tecnológico Nacional de México, Campus Culiacán](https://www.culiacan.tecnm.mx/posgrados/maestria-en-ciencias-de-la-computacion/)
