import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int minDia = 24 * 60;

        int hora = scanner.nextInt();
        int min = scanner.nextInt();

        int mTotales = (hora * 60) + min;
        int mRestantes = minDia - mTotales;

        System.out.println(mRestantes);


    }
}