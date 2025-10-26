import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez votre poids (en kg) : ");
        double poids = sc.nextDouble();
        System.out.print("Entrez votre taille (en m) : ");
        double taille = sc.nextDouble();
        double imc = poids / (taille * taille);
        System.out.println("Votre IMC est : " + imc);
        sc.close();
    }
}