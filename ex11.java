import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrer un nombre n : ");
        int n = input.nextInt();

        int somme = 0;

        // ----- 1️ Avec for -----
        for (int i = 1; i <= n; i++) {
            somme = somme + i;
        }
        System.out.println("Somme (avec for) = " + somme);

        // ----- 2️ Avec while -----
        int j = 1;
        int somme2 = 0;

        while (j <= n) {
            somme2 = somme2 + j;
            j++;
        }
        System.out.println("Somme (avec while) = " + somme2);

        input.close();
    }
}