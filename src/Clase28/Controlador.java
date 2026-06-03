package Clase28;
import java.util.ArrayList;

public class Controlador {
    private ArrayList<Asignatura> asignatura;
    
    public ArrayList<Asignatura> getAsignaturas(){
        return asignatura;
    }

    public Controlador() {
        asignatura=new ArrayList<Asignatura>();
    }

    public Controlador(ArrayList<Asignatura> asignatura) {
        this.asignatura = asignatura;
    }
    
    public int cantidadAsignaturas(){
        return asignatura.size();
    }
    
    public int porcentAsig(int num){
        int contAsig=0;
        for(Asignatura a: asignatura){
            if (a.getCreditos()==num){
                contAsig++;
            }
        }
        return (contAsig*100)/asignatura.size();
    }
    
    public int sumatoriaCreditos(int index, int sum){
        if(index==0){
            return asignatura.get(index).getCreditos() + sum;
        }
        return sumatoriaCreditos(index-1, sum) + sum;
    }
}