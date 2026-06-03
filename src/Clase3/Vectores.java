package Clase3;

public class Vectores {
    public static void main(String[] args){
        int vector[] = new int[5];
        
        for (int i=0; i<vector.length; i++){
            vector[i]=i;
        }
        
        for (int i=0; i<vector.length; i++){
            vector[i]*=3;
            System.out.println(vector[i]);
        }
        
        for (int i=0; i<vector.length; i++){
            int sum = 0;
            sum += vector[i];
            System.out.println(sum);
        }        
    }
}
