import java.util.*;
public class hesapm {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Hesap Makinesi");
        System.out.println("İlk sayıyı girin:");
        double sayi1 = Scanner.nextDouble();
        System.out.println("İkinci sayıyı girin:");
        double sayi2 = Scanner.nextDouble();
        
        System.out.println("1-Toplama");
        System.out.println("2-Çıkarma");
        System.out.println("3-Çarpma");
        System.out.println("4-Bölme");
        System.out.println("Diğer İşlemler");
        System.out.println("Diğer İşlemlerde sadece ilk sayı referans alınır:");
        System.out.println("5-Karesini Hesaplama");
        System.out.println("6-Karekök Hesaplama");
        System.out.println("7-Üssünü Hesaplama");
        System.out.println("Seçiminizi Yapın:");
        int sonuc = Scanner.nextInt();

        switch (sonuc) {
            case 1:
                System.out.println("Sonuç: " + (sayi1 + sayi2));
                break;
            case 2:
                System.out.println("Sonuç: " + (sayi1 - sayi2));
                break;
            case 3:
                System.out.println("Sonuç: " + (sayi1 * sayi2));
                break;
            case 4:
                if (sayi2 != 0) {
                    System.out.println("Sonuç: " + (sayi1 / sayi2));
                } else {
                    System.out.println("Hata: Bir sayı 0'a bölünemez!");
                }
                break;
            case 5:
                System.out.println("İlk sayının karesi: " + (sayi1 * sayi1));
                break;
            case 6:
                if (sayi1 >= 0) {
                    System.out.println("İlk sayının karekökü: " + Math.sqrt(sayi1));
                } else {
                    System.out.println("Hata: Negatif bir sayının karekökü hesaplanamaz!");
                }
                break;
            case 7:
                System.out.println("Sonuç: " + Math.pow(sayi1, sayi2));
                break;
            default:
                System.out.println("Hata: Geçersiz seçim yaptınız!");
                break;
        }
    }
}
