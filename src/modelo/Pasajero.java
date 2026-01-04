package modelo;

public class Pasajero {
    private int id;
    private String nombreCompleto;
    private String documento; //cedula o pasaporte
    private String nacionalidad;

    //constructor...
    public Pasajero(int id, String nombreCompleto, String documento, String nacionalidad) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.nacionalidad = nacionalidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    @Override
    public String toString() {
        return "Pasajero=" +
                "id" + id +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", documento='" + documento + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                '.';
    }
}
