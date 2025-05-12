import java.util.*;
public class örnek{
    public static void main(String[]args){
        Scanner scanner = new Scanner (System.in);
        System.out.println("Sayı gir");
        double rakam = scanner.nextDouble();
        if((rakam *10)%10!=0)
        System.out.println("sayı ondalık");
        else 
        System.out.println("sayı tamsayı");
        double fonksiyon=1;
        for(double i=1; i<=rakam; i++)
        fonksiyon=fonksiyon*i;
        System.out.println(rakam+"!"+fonksiyon);
    }
}