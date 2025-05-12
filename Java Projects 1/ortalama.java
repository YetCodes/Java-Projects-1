import java.util.*;
public class ortalama{
    public static void main (String[]args){
        Scanner Scanner=new Scanner(System.in);
        System.out.println("ilk not");
        double sayi1 = Scanner.nextDouble();
        System.out.println("ikinci noot");
        double sayi2 = Scanner.nextDouble();
        double sonuc=(sayi1+sayi2);
        if (sonuc<=50){
            System.out.println("başarısız");
        }
        else {
            System.out.println("basarılı");
        
    }
}
}