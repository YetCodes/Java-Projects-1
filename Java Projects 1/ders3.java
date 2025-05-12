import java.util.*;

public class ders3
{
    public static void main(String[]args) {
  Scanner input= new Scanner (System.in);
  int faktöriyel=1;
  System.out.println("Bir sayı giriniz");
  int sayi = input.nextInt();
  for(int i=1; i<=sayi; i++){
      faktöriyel=faktöriyel * i;
  }
  System.out.println(sayi+"!=" + faktöriyel);
   
}
}