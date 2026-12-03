package algoritmos;

import java.util.function.Function;

/** Búsqueda binaria de todas las filas cuyo valor EMPIEZA por el criterio digitado. */
public final class BusquedaBinaria {

    private BusquedaBinaria() { }

    /** Rango [inicio, fin] (ambos inclusive) de coincidencias. */
    public record Rango(int inicio, int fin) {
        public int cantidad() {
            return fin - inicio + 1;
        }
    }

    /**
     * El arreglo debe estar ordenado por el mismo valor que devuelve {@code clave}.
     * Se hacen dos búsquedas binarias: el primer elemento que coincide y el
     * primero que ya no coincide. Todo lo que queda en medio cumple el criterio.
     *
     * @return el rango de coincidencias o {@code null} si no hay ninguna
     */
    public static <T> Rango buscarPorPrefijo(T[] datos, Function<T, String> clave, String criterio) {
        int inicio = limite(datos, clave, criterio, 0);   // primer cmp >= 0
        int fin = limite(datos, clave, criterio, 1) - 1;  // último cmp == 0
        return inicio <= fin ? new Rango(inicio, fin) : null;
    }

    /** Primer índice cuya comparación con el criterio sea >= umbral. */
    private static <T> int limite(T[] datos, Function<T, String> clave, String criterio, int umbral) {
        int bajo = 0;
        int alto = datos.length;
        while (bajo < alto) {
            int medio = (bajo + alto) >>> 1;
            if (compararPrefijo(clave.apply(datos[medio]), criterio) < umbral) {
                bajo = medio + 1;
            } else {
                alto = medio;
            }
        }
        return bajo;
    }

    /** Compara solo los primeros caracteres del valor (tantos como tenga el criterio). */
    private static int compararPrefijo(String valor, String criterio) {
        String prefijo = valor.length() > criterio.length() ? valor.substring(0, criterio.length()) : valor;
        return Integer.signum(prefijo.compareToIgnoreCase(criterio));
    }
}