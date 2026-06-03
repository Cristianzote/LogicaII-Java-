package Clase28;
import java.util.ArrayList;

public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    private int semestre;
    private ArrayList<Grupo> grupos;

    public Asignatura(String codigo, String nombre, int creditos, int semestre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.semestre = semestre;
        this.grupos = new ArrayList<Grupo>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public ArrayList<Grupo> getGrupos() {
        return grupos;
    }

    public void setGrupos(ArrayList<Grupo> grupos) {
        this.grupos = grupos;
    }
    
    public void addGrupo(Grupo grupo){
        this.grupos.add(grupo);
    }
    
    @Override
    public String toString(){
        String str="Asignatura: "+nombre+"\nCodigo: "+codigo+"\nCreditos: "+creditos+"\nSemestre"+semestre+"\nGrupos:";
        for(Grupo g: grupos){
            str+="\n\n"+g.toString();
        }
        return str;
    }
}
