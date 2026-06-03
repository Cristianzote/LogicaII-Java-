package Clase22;

public class Empleado {
    private String nombre;
    private String genero;
    private String ciudad;
    private boolean casado;
    private String experiencia;

    public Empleado() {
    }

    public Empleado(String nombre, String genero, String ciudad, boolean casado, String experiencia) {
        this.nombre = nombre;
        this.genero = genero;
        this.ciudad = ciudad;
        this.casado = casado;
        this.experiencia = experiencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public boolean isCasado() {
        return casado;
    }

    public void setCasado(boolean casado) {
        this.casado = casado;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }
    
    @Override
    public String toString(){
        String str;
        str="\nNombre: "+nombre+"\nGenero: "+genero+"\nCiudad: "+ciudad+"\nCasado: "+casado+"\nExperiencia: "+experiencia;
        return str;
    }
}
