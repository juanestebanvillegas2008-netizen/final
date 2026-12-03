package controlador;

import algoritmos.BusquedaBinaria;
import algoritmos.BusquedaBinaria.Rango;
import algoritmos.Quicksort;
import modelo.ColumnaPredio;
import modelo.RepositorioPredios;
import vista.VistaPredios;

/** Conecta la vista con el modelo y los algoritmos. */
public class ControladorPredios {

    private final RepositorioPredios repositorio;
    private final VistaPredios vista;

    public ControladorPredios(RepositorioPredios repositorio, VistaPredios vista) {
        this.repositorio = repositorio;
        this.vista = vista;
        vista.alBuscar(e -> buscar());
        vista.alOrdenar(e -> ordenar());
    }

    public void iniciar() {
        vista.mostrarPredios(repositorio.getPredios());
        vista.mostrarEstado(repositorio.cantidad() + " predios cargados");
        vista.setVisible(true);
    }

    private void ordenar() {
        ColumnaPredio columna = vista.getColumnaSeleccionada();
        long inicio = System.nanoTime();
        ordenarPor(columna);
        long duracion = System.nanoTime() - inicio;

        vista.mostrarPredios(repositorio.getPredios());
        vista.mostrarTiempo(formatearTiempo(duracion));
        vista.mostrarEstado("Ordenado por " + columna);
    }

    private void buscar() {
        String criterio = vista.getCriterio();
        if (criterio.isEmpty()) {
            vista.mostrarAviso("Digite un criterio de búsqueda.");
            return;
        }
        ColumnaPredio columna = vista.getColumnaSeleccionada();

        // El tiempo incluye TODO el proceso: ordenar + buscar.
        long inicio = System.nanoTime();
        ordenarPor(columna);
        Rango rango = BusquedaBinaria.buscarPorPrefijo(
                repositorio.getPredios(), columna::valorDe, criterio);
        long duracion = System.nanoTime() - inicio;

        vista.mostrarPredios(repositorio.getPredios());
        vista.mostrarTiempo(formatearTiempo(duracion));

        if (rango == null) {
            vista.limpiarSeleccion();
            vista.mostrarEstado("Sin resultados para \"" + criterio + "\" en " + columna);
        } else {
            vista.seleccionarFilas(rango.inicio(), rango.fin());
            vista.mostrarEstado(rango.cantidad() + " resultado(s) para \"" + criterio + "\" en " + columna);
        }
    }

    private void ordenarPor(ColumnaPredio columna) {
        Quicksort.ordenar(repositorio.getPredios(), columna.comparador());
    }

    /** Formato HH:mm:ss.mmm (ej. 00:00:00.053). */
    private String formatearTiempo(long nanos) {
        long ms = nanos / 1_000_000;
        return String.format("%02d:%02d:%02d.%03d",
                ms / 3_600_000, (ms / 60_000) % 60, (ms / 1000) % 60, ms % 1000);
    }
}