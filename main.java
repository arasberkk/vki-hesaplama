import java.util.Scanner;
public class vki_hesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kilo,boy, total = 0;

        System.out.println(" lütfen Boyunuzu metre cinsinden giriniz : " );
        boy = input.nextDouble();

        System.out.println("lütfen kilonuzu giriniz :");
        kilo = input.nextDouble();

        total = kilo/ (boy* boy);

        System.out.println("vki sonucunuz : "+ total);





    }
}
