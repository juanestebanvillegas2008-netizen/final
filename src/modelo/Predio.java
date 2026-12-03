package modelo;

/** Representa una fila del archivo de predios. */
public class Predio {

    private final String npn;
    private final String municipio;
    private final String direccion;
    private final String ficha;

    public Predio(String npn, String municipio, String direccion, String ficha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn()       { return npn; }
    public String getMunicipio() { return municipio; }
    public String getDireccion() { return direccion; }
    public String getFicha()     { return ficha; }
}