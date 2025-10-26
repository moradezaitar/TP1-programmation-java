import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrer le premier nombre (a): ");
        int a = input.nextInt();

        System.out.print("Entrer le deuxième nombre (b): ");
        int b = input.nextInt();

        System.out.print("Entrer le troisième nombre (c): ");
        int c = input.nextInt();
        int max;
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        System.out.println("Le plus grand nombre est : " + max);

        input.close();
    }
}