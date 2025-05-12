import java.util.*;
public class sayirasgele{
    public static void main(String[]args){
        for(int i=0; i<7; i++){
            Random rsayi = new Random();
            int s=7+rsayi.nextInt(70);
            System.out.println(i+1 + ".sayi :" + s);
        }
        
    }
}