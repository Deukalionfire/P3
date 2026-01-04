package modelo;

import java.util.List;

public class Avion {
    private int codigo;
    private String modelo;
    private int capacidad;

    //una lista de asientos diseñada para alamcenar
    private List<Asiento> listaAsientos; //se inyecta al cargar

    //constructor
    public Avion(int codigo, String modelo, int capacidad) {
        this.codigo = codigo;
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public List<Asiento> getListaAsientos() {
        return listaAsientos;
    }

    public void setListaAsientos(List<Asiento> listaAsientos) {
        this.listaAsientos = listaAsientos;
    }

    //metodo toString

    @Override
    public String toString() {
        return "Avion=" +
                "codigo=" + codigo +
                ", modelo='" + modelo + '\'' +
                ", capacidad=" + capacidad +
                ", listaAsientos=" + listaAsientos +
                '.';
    }
}
