package modelo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Lee el archivo plano (CSV) y mantiene la lista de predios en memoria. */
public class RepositorioPredios {

    private Predio[] predios = new Predio[0];

    public void cargar(Path archivo) throws IOException {
        List<Predio> lista = new ArrayList<>(55_000);
        try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            lector.readLine(); // encabezado
            String linea;
            while ((linea = lector.readLine()) != null) {
                Predio predio = convertirLinea(linea);
                if (predio != null) {
                    lista.add(predio);
                }
            }
        }
        predios = lista.toArray(new Predio[0]);
    }

    /**
     * Formato: npn,municipio,direccion,ficha.
     * La dirección puede contener comas, por eso se toma todo lo que hay
     * entre la segunda coma y la última.
     */
    private Predio convertirLinea(String linea) {
        if (linea.isBlank()) {
            return null;
        }
        int coma1 = linea.indexOf(',');
        int coma2 = linea.indexOf(',', coma1 + 1);
        int ultimaComa = linea.lastIndexOf(',');
        if (coma1 < 0 || coma2 < 0 || ultimaComa < coma2) {
            return null;
        }
        String npn = linea.substring(0, coma1).trim();
        String municipio = linea.substring(coma1 + 1, coma2).trim();
        String direccion = linea.substring(coma2 + 1, ultimaComa).trim();
        String ficha = linea.substring(ultimaComa + 1).trim();
        return new Predio(npn, municipio, direccion, ficha);
    }

    public Predio[] getPredios() {
        return predios;
    }

    public int cantidad() {
        return predios.length;
    }
}