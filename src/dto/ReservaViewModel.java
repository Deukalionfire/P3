package dto;

public class ReservaViewModel {

    // Datos que vienen de la Consola/UI (no necesitamos el Pasajero, Asiento u Vuelo completos, solo sus claves/datos)
    private String documentoPasajero;
    private String nombrePasajero;
    private String nacionalidadPasajero;
    private String codigoVuelo;
    private int numeroAsiento;

    // ... (Constructor, Getters y Setters)

    public ReservaViewModel(String documentoPasajero, String nombrePasajero, String nacionalidadPasajero, String codigoVuelo, int numeroAsiento) {
        this.documentoPasajero = documentoPasajero;
        this.nombrePasajero = nombrePasajero;
        this.nacionalidadPasajero = nacionalidadPasajero;
        this.codigoVuelo = codigoVuelo;
        this.numeroAsiento = numeroAsiento;
    }

    public String getDocumentoPasajero() {
        return documentoPasajero;
    }

    public void setDocumentoPasajero(String documentoPasajero) {
        this.documentoPasajero = documentoPasajero;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public void setNombrePasajero(String nombrePasajero) {
        this.nombrePasajero = nombrePasajero;
    }

    public String getNacionalidadPasajero() {
        return nacionalidadPasajero;
    }

    public void setNacionalidadPasajero(String nacionalidadPasajero) {
        this.nacionalidadPasajero = nacionalidadPasajero;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public void setNumeroAsiento(int numeroAsiento) {
        this.numeroAsiento = numeroAsiento;
    }
}