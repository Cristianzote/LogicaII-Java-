package Clase28;

public class Grupo {
    private String codigo;
    private String horario;
    private String aula;
    private String profesor;

    public Grupo(String codigo, String horario, String aula, String profesor) {
        this.codigo = codigo;
        this.horario = horario;
        this.aula = aula;
        this.profesor = profesor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
    
    
    @Override
    public String toString(){
        String str="Codigo: "+codigo+"\nHorario: "+horario+"\nAula: "+aula+"\nProfesor: "+profesor;
        return str;
    }
}
