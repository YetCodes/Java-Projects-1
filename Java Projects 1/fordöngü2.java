import java.util.*;
public class fordöngü2{
    public static void main(String[]args){
        int sonuc=0;
        int sonucc=0;
        for(int i=0; i<=100000; i+=100){
            sonuc=sonuc+i;
        }
        for(int k=0; k>=100; k+=100){
            sonucc=sonucc+k;
        }
        System.out.println(sonucc+sonuc);
        
    }
}