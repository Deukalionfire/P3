package modelo;

import java.time.LocalTime;
import java.time.LocalDate;

public class Vuelo {

    private String codigoVuelo;
    private LocalDate fechaPartida;
    private LocalDate fechaLlegada;
    private LocalTime horaPartida;
    private LocalTime horaLlegada;
    private String lugarPartida;
    private String lugarLlegada;
    private Avion avion;

    //constructor
    public Vuelo(String codigoVuelo, LocalDate fechaPartida, LocalDate fechaLlegada, LocalTime horaPartida, LocalTime horaLlegada, String lugarPartida, String lugarLlegada, Avion avion) {
        this.codigoVuelo = codigoVuelo;
        this.fechaPartida = fechaPartida;
        this.fechaLlegada = fechaLlegada;
        this.horaPartida = horaPartida;
        this.horaLlegada = horaLlegada;
        this.lugarPartida = lugarPartida;
        this.lugarLlegada = lugarLlegada;
        this.avion = avion;
    }


    public Vuelo(Vuelo vuelo) {
        this.codigoVuelo = vuelo.getCodigoVuelo();
        this.fechaPartida = vuelo.getFechaPartida();
        this.fechaLlegada = vuelo.getFechaLlegada();
        this.horaPartida = vuelo.getHoraPartida();
        this.horaLlegada = vuelo.getHoraLlegada();
        this.lugarPartida = vuelo.getLugarPartida();
        this.lugarLlegada = vuelo.getLugarLlegada();
        this.avion = vuelo.getAvion();
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public LocalDate getFechaPartida() {
        return fechaPartida;
    }

    public void setFechaPartida(LocalDate fechaPartida) {
        this.fechaPartida = fechaPartida;
    }

    public LocalDate getFechaLlegada() {
        return fechaLlegada;
    }

    public void setFechaLlegada(LocalDate fechaLlegada) {
        this.fechaLlegada = fechaLlegada;
    }

    public LocalTime getHoraPartida() {
        return horaPartida;
    }

    public void setHoraPartida(LocalTime horaPartida) {
        this.horaPartida = horaPartida;
    }

    public LocalTime getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(LocalTime horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public String getLugarPartida() {
        return lugarPartida;
    }

    public void setLugarPartida(String lugarPartida) {
        this.lugarPartida = lugarPartida;
    }

    public String getLugarLlegada() {
        return lugarLlegada;
    }

    public void setLugarLlegada(String lugarLlegada) {
        this.lugarLlegada = lugarLlegada;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    @Override
    public String toString() {
        return "Vuelo=" +
                "codigoVuelo=" + codigoVuelo +
                ", fechaPartida=" + fechaPartida +
                ", fechaLlegada=" + fechaLlegada +
                ", horaPartida=" + horaPartida +
                ", horaLlegada=" + horaLlegada +
                ", lugarPartida='" + lugarPartida + '\'' +
                ", lugarLlegada='" + lugarLlegada + '\'' +
                ", avion=" + avion +
                '.';
    }

}
