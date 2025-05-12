import java.util.*;
public class ForOrneği{
    public static void main (String[]args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("sayı gir");
        int deger=Scanner.nextInt();
        int faktoriyel = 1;
        for(int i=1; i<=deger; i++){
            faktoriyel=faktoriyel * i;
        }
        System.out.println(deger+"!"+faktoriyel);
    }
}