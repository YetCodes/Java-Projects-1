import java.util.*;
public class trafik{
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("ışık hangi renk?");
        System.out.println("1-Yeşil");
        System.out.println("2-Sarı");
        System.out.println("3-Kırmızı");
        int sayi=Scanner.nextInt();
        int grup=0;
        if(sayi==1)grup=1;
        else if(sayi==2)grup=2;
        else if(sayi==3)grup=3;
        switch(grup){
            case 1:
                System.out.println("Devam et");
                break;
                case 2:
                    System.out.println("Uyarı");
                    break;
                    case 3:
                        System.out.println("Dur");
                        break;
                        default :
                            System.out.println("Hatalı Giriş");
                            break;
        }
        
    }
}