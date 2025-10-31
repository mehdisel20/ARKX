import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNotFoundExample {
    public static void main(String[] args) {
        try {
            File file = new File("data.txt");

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Erreur: Le fichier spécifié n'a pas été trouvé !");
            System.out.println("Details :" + e.getMessage());
        }
    }
}
