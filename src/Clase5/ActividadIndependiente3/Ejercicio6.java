package Clase5.ActividadIndependiente3;

import java.util.Arrays;

public class Ejercicio6 {
    public static void main(String[] args){
        int aMax=0, aMin=0;
        int[] a = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
        int[] b = new int[20];
        
        for(int i = 0; i<=a.length; i++){
            if (aMax<i || aMax==0){
                aMax=i;
            }if(aMin>i || aMin==0)
                aMin=i;
        }
        
        System.out.println("Minimo: "+aMin);
        System.out.println("Maximo: "+aMax);
        
        for (int i=0;i<20;i++){
            if(i<10)
                b[i]=aMax*a[i+10];
            else
                b[i]=aMin*a[i-10];
        }
        
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
