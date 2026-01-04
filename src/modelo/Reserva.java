package modelo;

public class Reserva {
    private String codigoReserva;
    private Pasajero pasajero;
    private Asiento asiento;
    private Vuelo vuelo;

    //constructor
    public Reserva(String codigoReserva, Pasajero pasajero, Asiento asiento, Vuelo vuelo) {
        this.codigoReserva = codigoReserva;
        this.pasajero = pasajero;
        this.asiento = asiento;
        this.vuelo = vuelo;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }

    public Asiento getAsiento() {
        return asiento;
    }

    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    @Override
    public String toString() {
        return "Reserva=" +
                "codigoReserva=" + codigoReserva +
                ", pasajero=" + pasajero +
                ", asiento=" + asiento +
                ", vuelo=" + vuelo +
                '.';
    }
}
