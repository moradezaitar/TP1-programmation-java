import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrer la note (0 à 20) : ");
        double note = input.nextDouble();

        if (note < 0 || note > 20) {
            System.out.println("Note invalide !");
        } else if (note >= 16) {
            System.out.println("Mention : A");
        } else if (note >= 14) {
            System.out.println("Mention : B");
        } else if (note >= 12) {
            System.out.println("Mention : C");
        } else if (note >= 10) {
            System.out.println("Mention : D");
        } else {
            System.out.println("Mention : F");
        }

        input.close();
    }
}