package modelo;

public class Asiento {
    private int numeroAsiento;
    private String clase;
    private EstadoAsiento estadoAsiento;

    //constructores
    public Asiento(int numeroAsiento, String clase) {
        this.numeroAsiento = numeroAsiento;
        this.clase = clase;
        this.estadoAsiento = EstadoAsiento.DISPONIBLE;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public void setNumeroAsiento(int numeroAsiento) {
        this.numeroAsiento = numeroAsiento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public EstadoAsiento getEstadoAsiento() {
        return estadoAsiento;
    }

    public void setEstadoAsiento(EstadoAsiento estadoAsiento) {
        this.estadoAsiento = estadoAsiento;
    }

    @Override
    public String toString() {
        return "Asiento" +
                "numeroAsiento=" + numeroAsiento +
                "clase = " + clase +
                ",estadoAsiento=" + estadoAsiento +
                '.';
    }

    //metodo para ocupar el asiento
    public void ocupar(){
        this.estadoAsiento = EstadoAsiento.OCUPADO;
    }

    //metodo para liberar el asiento
    public void liberar(){
        this.estadoAsiento = EstadoAsiento.DISPONIBLE;
    }
}
