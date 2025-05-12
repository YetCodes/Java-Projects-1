import java.util.*;
public class DoWhileOrnek3{
    public static void main(String[]args){
    int sayi1=(int) (Math.random() *10);
    int sayi2=(int) (Math.random() *10);
    
    Scanner Scanner=new Scanner(System.in);
    int cevap;
    do{
        System.out.println(sayi1+"+"+sayi2+" = ?");
        cevap=Scanner.nextInt();
    if(cevap!= sayi1+sayi2)
    System.out.println("Yanlis Cevap TEKRAR DENE..");
    }
    while (cevap!=sayi1+sayi2);
    System.out.println("Dogru Cevap");
}
}