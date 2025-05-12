import java.util.*;
public class DersteDoWhileOrnek4{
    public static void main(String[]args){
        int sayi1=(int) (Math.random()*101);
        Scanner Scanner=new Scanner(System.in);
        System.out.println("0 ile 100 arasında bir sayı giriniz");
        System.out.println("\n Tahmin Et");
        int tahmin=Scanner.nextInt();
        if(tahmin==sayi1){
            System.out.println("Evet Eşit"+sayi1);
        }
        else if(tahmin>sayi1){
        System.out.println("Büyük");
    }
        else{
        System.out.println("Küçük");
    }
}
}