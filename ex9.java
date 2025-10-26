import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrer un nombre pour afficher sa table de multiplication : ");
        int n = input.nextInt();

        System.out.println("Table de multiplication de " + n + " :");

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        input.close();
    }
}