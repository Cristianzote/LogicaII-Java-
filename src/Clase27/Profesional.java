package Clase27;

public class Profesional {
    private String nombre;
    private String rethus;
    private String documento;
    private String profesion;

    public Profesional(String nombre, String rethus, String documento, String profesion) {
        this.nombre = nombre;
        this.rethus = rethus;
        this.documento = documento;
        this.profesion = profesion;
    }

    public Profesional() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRethus() {
        return rethus;
    }

    public void setRethus(String rethus) {
        this.rethus = rethus;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }
}
