import java.util.*;
public class örnek4{
    public static void main (String[]args){
        Scanner Scanner = new Scanner(System.in);
     
        System.out.println("HESAP MAKİNESİ");
        System.out.println("İLK SAYI");
        Double sayi1=Scanner.nextDouble();
        System.out.println("İKİNCİ SAYI");
        Double sayi2=Scanner.nextDouble();
        
        System.out.println("1 - Toplama");
        System.out.println("2 - Çıkarma");
        System.out.println("3 - Çarpma");
        System.out.println("4 - Bölme");
           int Hesap = Scanner.nextInt();
        switch(Hesap){
            case 1:
                System.out.println("Toplama"+(sayi1+sayi2));
              break;
              case 2:
                  System.out.println("Çıkarma"+(sayi1-sayi2));
                  break;
                  case 3:
                      System.out.println("Çarpma"+(sayi1*sayi2));
                  break;
                  case 4:
                      System.out.println("Bölme"+(sayi1/sayi2));
                      break;
                      default:
                          System.out.println("YANLIŞ İŞLEM YAPMAYA ÇALIŞIYORSUNUZ!");
                          
                
        }
        }
    
    }
