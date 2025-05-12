import java.util.*;
public class vicutkitle{
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Boyunuzu giriniz = (Cm cinsinden)");
        double boy = Scanner.nextDouble();
        System.out.println("Kilonuzu giriniz = (Kg cinsinden)");
        double kilo = Scanner.nextDouble();
        boy=boy/100;
        int endeks=(int)Math.round(kilo/(boy*boy));
        //Math.round = Sayıyı yuvarlar
        System.out.println("Vicut Kitle Endeksiniz :" +endeks);
        int grup=0;
        if(endeks>=35)grup=1;
        else if(endeks>=25&&endeks<=29) grup=2;
        else if(endeks>=20&&endeks<=24)grup=3;
        else if(endeks<=19)grup=4;
            
        
        switch(grup){
            
            case 1:
                System.out.println("Obez");
                break;
                case 2:
                    System.out.println("Fazla Kilolu");
                    break;
                    case 3:
                        System.out.println("Normal Kilo");
                        break;
                        case 4: 
                            System.out.println("Fazla Zayıf");
                        break;
                        default:
                            System.out.println("Hatalı Değerler Girdiniz");
                            break;
                
        }
    }
}