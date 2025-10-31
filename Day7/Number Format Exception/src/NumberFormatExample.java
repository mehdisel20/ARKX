import java.util.Scanner;

public class NumberFormatExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Entrer un nombre entier: ");
            String input = scanner.nextLine();

            int number = Integer.parseInt(input);
            System.out.println("Vous avez entrer le nombre :" + number);

        } catch (NumberFormatException e) {
            System.out.println("Erreur , veuillez entrer un entier ");
            System.out.println("Details :" + e.getMessage());
        }
    }
}
