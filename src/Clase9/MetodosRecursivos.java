package Clase9;
import javax.swing.*;

public class MetodosRecursivos {
    public static void main(String[] args){
        int n=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite el numero al que le desea calcular su factorial"));
        JOptionPane.showMessageDialog(null, "Factorial de "+n+": "+Factorial(n)
            +"\nFactorial (recursivo) de "+n+": "+FactorialRec(n));
    }
    
    public static float Factorial(int n){
        float res=1;
        for(int i=n; i>=1; i--){
            res*=i;
        }
        return res;
    }
    
    public static float FactorialRec(int n){
        if(n==1){
            return 1;
        }else{
            return n*FactorialRec(n-1);
        }
    }
}
