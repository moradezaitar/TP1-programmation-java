import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la température en Celsius : ");
        double c = sc.nextDouble();
        double f = c * 9 / 5 + 32;
        System.out.println("La température en Fahrenheit est : " + f);
        sc.close();
    }
}