import java.util.*;
public class kahvemak{
    public static void main(String[]args){
        Scanner Scanner = new Scanner (System.in);
        System.out.println("1- Coffee");
        System.out.println("2- Espresso");
        System.out.println("3- Cappucino");
        System.out.println("4 - Flat White");
        System.out.println("5 - Chai Tea Latte");
        
        int grup=Scanner.nextInt();
        switch (grup){
            case 1:
                System.out.println("Coffee");
                break;
            case 2:
                System.out.println("Espresso");
                System.out.println("yumusak mı yogun mu");
                System.out.println("1 - yumusak");
                System.out.println("2 - yogun");
                
                int secenek = Scanner.nextInt();
                switch(secenek){
                    case 1:
                        System.out.println("yumusak");
                        break;
                        case 2:
                             System.out.println("yogun");
                             break;
                             default :
                                 System.out.println("hatalı");
                                 break;
                }
                break;
        }
        
        
        
        
        }
    }
