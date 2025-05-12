import java.util.*;
public class DoWhileOrnek2{
    public static void main(String[]args){
        Scanner Scanner = new Scanner (System.in);
        int sayi;
        System.out.println("Negatif bir sayı girin");
        do{
            System.out.println("Sayı girin");
             sayi=Scanner.nextInt();
        }
        while(sayi>=0);
        System.out.println("Devam ediyor");
            
    
    }
}