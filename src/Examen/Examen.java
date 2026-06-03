package Examen;
import java.util.Arrays;
import javax.swing.*;

//Cristian David Ramirez Vargas
//Realice un vector en java que cree un vector que almacene datos numericos;
/*El tamaño y los elementos del vector deben ser proporcionados por el usuario. Muestre el
vector, obtenga el valor maximo y posición o posiciones dentro del vector e
identifique el valor minimo y su posicion dentro del vector*/
public class Examen {
    public static void main(String[] args){
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de elementos del arreglo: "));
        int[] vec = new int[n];
        int minPos=0, maxPos=0, min=0, max=0;
        boolean minAsignado=false, maxAsignado=false;
        
        for(int i = 0; i<n;i++){
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite el "+(i+1)+" numero: "));
            vec[i]=num;
            //if(i>max || maxAsignado==false){
            if(vec[i]>max || maxAsignado==false){
                maxAsignado=true;
                max=vec[i];
                maxPos=i;
            }
            //if(i<min || minAsignado==false){
            if(vec[i]<min || minAsignado==false){
                minAsignado=true;
                System.out.println("Minimo asignado");
                min=vec[i];
                minPos=i;
            }
        }
        JOptionPane.showMessageDialog(null, 
                "Arreglo: "+Arrays.toString(vec)+
                        "\nEl valor maximo es "+max+" en la posición "+maxPos+
                        "\nEl valor minimo es "+min+" en la posición "+minPos);
    }
}