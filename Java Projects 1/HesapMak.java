import java.util.*;
public class HesapMak {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("İlk sayı:");
        int sayi1 = scanner.nextInt();
        System.out.println("İkinci sayı:");
        int sayi2 = scanner.nextInt();
        
        System.out.println("İşlem seçiniz (+, -, *, /):");
        char operator = scanner.next().charAt(0);
        double sonuc = 0;

        if (operator == '+') {
            sonuc = sayi1 + sayi2;
        } else if (operator == '-') {
            sonuc = sayi1 - sayi2;
        } else if (operator == '*') {
            sonuc = sayi1 * sayi2;
        } else if (operator == '/') {
            if (sayi2 == 0) {
                System.out.println("Sayı 0'a bölünemez.");
                return;
            } else {
                sonuc = (double) sayi1 / sayi2;
            }
        } else {
            System.out.println("Hatalı operatör girdiniz.");
            return;
        }
        
        System.out.println("Sonuç: " + sonuc);
    }
}
