import java.util.*;
public class quiz{
    public static void main(String[]args){
        Random rasgele = new Random();
        int sayac = 0;
        int sayi1=rasgele.nextInt(100);
        int sayi2=rasgele.nextInt(100);
        System.out.println("ilk sayı : "+sayi1);
        System.out.println("ikinci sayı : "+sayi2);
        int min = Math.min(sayi1,sayi2);
        int max = Math.min(sayi1,sayi2);
        int sonuc=0;
        for (int i=min;1 <= max; i++){
            if(i%2==0){
                System.out.println(i);
                sonuc++;
                
            }
        }
        System.out.println("Çift"+sonuc);
        
        
        
        
        
    }
}