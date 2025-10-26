import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        int n = input.nextInt();
        long fact = 1; 
        if (n < 0) {
            System.out.println("La factorielle n'existe pas pour les nombres négatifs !");
        } else {
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }
            System.out.println("La factorielle de " + n + " est : " + fact);
        }
        input.close();
    }
}