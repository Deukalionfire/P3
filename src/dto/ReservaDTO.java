package dto;



public class ReservaDTO {

    //lo unico que se recibe desde la presentacion es estos atributos
    //estos seran necesarios para poder crear la reservaEntity
    private String codigoVuelo;
    private int numeroAsiento;
    private String nombrePasajero;
    private String cedulaPasajero;
    private String nacionalidad;

    public ReservaDTO(String codigoVuelo, int numeroAsiento, String nombrePasajero, String cedulaPasajero, String nacionalidad) {
        this.codigoVuelo = codigoVuelo;
        this.numeroAsiento = numeroAsiento;
        this.nombrePasajero = nombrePasajero;
        this.cedulaPasajero = cedulaPasajero;
        this.nacionalidad = nacionalidad;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public String getCedulaPasajero() {
        return cedulaPasajero;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }
}
