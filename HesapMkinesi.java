import java.util.Scanner;

public class HesapMkinesi {
    public static void main(String[] args) {
        int sayi1,sayi2;
        String işlem;
        Scanner scan=new Scanner(System.in);
        System.out.print("ilk sayıyı  giriniz:");
         sayi1=scan.nextInt();

         System.out.print("ikinci sayıyı girin:");
         sayi2=scan.nextInt();
         System.out.println("\n+ -> Toplama\n- -> çıkarma\n* -> çarpma\n/ ->bölme");
         

         System.out.print("\nLütfen yapmak istediğiniz işlemi giriniz:");
         işlem=scan.next();
         
         switch(işlem){

            case "+":
            int toplam=sayi1+sayi2;
            System.out.println("sonuç:" +toplam);
            break;
            case "-":
            int fark=sayi1-sayi2;
            System.out.println("sonuç:"+fark);
            break;
            case "/":
            if (sayi2==0){
                System.out.println("İkinci sayı 0 dır . sonuç tanımsız our olur..");
                 }else{
                 int bölme=sayi1/sayi2;
                     System.out.println("sonuç:"+bölme);}
            break;
            case "*":
            int çarpma=sayi1*sayi2;
            System.out.println("sonuç:" +çarpma);
            break;
            default:
            System.out.println("geçersiz işlem girdiniz..");
            break;


         }
         
        }

    }
    
