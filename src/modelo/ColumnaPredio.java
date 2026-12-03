package modelo;

import java.util.Comparator;
import java.util.function.Function;

/** Columnas por las que se puede ordenar y buscar. */
public enum ColumnaPredio {

    NPN("NPN", Predio::getNpn),
    MUNICIPIO("Municipio", Predio::getMunicipio),
    DIRECCION("Dirección", Predio::getDireccion),
    FICHA("Ficha", Predio::getFicha);

    private final String titulo;
    private final Function<Predio, String> extractor;

    ColumnaPredio(String titulo, Function<Predio, String> extractor) {
        this.titulo = titulo;
        this.extractor = extractor;
    }

    public String valorDe(Predio predio) {
        return extractor.apply(predio);
    }

    /** Comparador (sin distinguir mayúsculas) por esta columna. */
    public Comparator<Predio> comparador() {
        return (a, b) -> valorDe(a).compareToIgnoreCase(valorDe(b));
    }

    @Override
    public String toString() {
        return titulo;
    }
}