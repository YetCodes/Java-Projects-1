import java.util.*;
public class casenot{
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);
        int vize;
        int finals;
        int sonuc;
        System.out.println("vize notunu gir");
        vize =Scanner.nextInt();
        System.out.println("final notunu gir");
        finals =Scanner.nextInt();
        sonuc=(vize*40/100+finals*60/100);
        System.out.println("Notunuz:"+sonuc);
        int grup=0;
        if(sonuc >= 85)grup = 1;
        else if(sonuc >= 80)grup = 2;
        else if(sonuc >=75)grup = 3;
        else if(sonuc >=70)grup = 4;
        else if(sonuc >=65) grup =5;
        else if(sonuc >=60) grup = 6;
        else if(sonuc >=55) grup =7;
        else grup = 8;
        switch(grup){
            case 1:
                System.out.println("AA");
                break;
            case 2:
                System.out.println("BA");
                break;
                case 3:
                    System.out.println("BB");
                    break;
                    case 4:
                        System.out.println("CB");
                        break;
                        case 5:
                            System.out.println("CC");
                            break;
                            case 6:
                            System.out.println("CD");
                            break;
                            case 7:
                            System.out.println("DD");
                            break;
                            default :
                           System.out.println("FF: Kaldınız");
                           break;



            
        }
    }
}