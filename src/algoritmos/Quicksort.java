package algoritmos;

import java.util.Comparator;

/** Ordenamiento rápido (Quicksort) con partición de Hoare y pivote mediana de tres. */
public final class Quicksort {

    private static final int UMBRAL_INSERCION = 16;

    private Quicksort() { }

    public static <T> void ordenar(T[] datos, Comparator<? super T> comparador) {
        ordenar(datos, 0, datos.length - 1, comparador);
    }

    private static <T> void ordenar(T[] datos, int inicio, int fin, Comparator<? super T> comparador) {
        // Se recurre sobre la parte menor y se itera sobre la mayor:
        // la pila de llamadas nunca supera O(log n).
        while (inicio < fin) {
            if (fin - inicio < UMBRAL_INSERCION) {
                insercion(datos, inicio, fin, comparador);
                return;
            }
            T pivote = medianaDeTres(datos, inicio, fin, comparador);
            int i = inicio;
            int j = fin;
            while (i <= j) {
                while (comparador.compare(datos[i], pivote) < 0) i++;
                while (comparador.compare(datos[j], pivote) > 0) j--;
                if (i <= j) {
                    intercambiar(datos, i++, j--);
                }
            }
            if (j - inicio < fin - i) {
                ordenar(datos, inicio, j, comparador);
                inicio = i;
            } else {
                ordenar(datos, i, fin, comparador);
                fin = j;
            }
        }
    }

    private static <T> T medianaDeTres(T[] d, int inicio, int fin, Comparator<? super T> c) {
        int medio = inicio + (fin - inicio) / 2;
        T a = d[inicio], b = d[medio], z = d[fin];
        if (c.compare(a, b) < 0) {
            if (c.compare(b, z) < 0) return b;
            return c.compare(a, z) < 0 ? z : a;
        }
        if (c.compare(a, z) < 0) return a;
        return c.compare(b, z) < 0 ? z : b;
    }

    private static <T> void insercion(T[] d, int inicio, int fin, Comparator<? super T> c) {
        for (int i = inicio + 1; i <= fin; i++) {
            T actual = d[i];
            int j = i - 1;
            while (j >= inicio && c.compare(d[j], actual) > 0) {
                d[j + 1] = d[j];
                j--;
            }
            d[j + 1] = actual;
        }
    }

    private static <T> void intercambiar(T[] d, int i, int j) {
        T temporal = d[i];
        d[i] = d[j];
        d[j] = temporal;
    }
}