import java.util.*;
public class DoWhileKullanıcıAdıDöngü{
    public static void main(String[]args){
        Scanner Scanner=new Scanner(System.in);
        String dogrukullaniciadi = "admin";
        String giris;
        do{
            System.out.println("kullanıcı adı girin");
            giris=Scanner.nextLine();
            
        }
        while(!giris.equals(dogrukullaniciadi));
        System.out.println("Giris  Basarılı");
    }
}