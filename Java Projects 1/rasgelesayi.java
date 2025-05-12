import java.util.*;
public class rasgelesayi{
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);
        double sonuc=Scanner.nextDouble();
        double sayi=9+ (double)Math.random()*90;
        
        System.out.println(sayi);
        System.out.println("sayı girin");
        double sayi1=Scanner.nextDouble();
        sonuc = sayi1+sayi;
        System.out.println("sonuc"+sonuc);
    }
}