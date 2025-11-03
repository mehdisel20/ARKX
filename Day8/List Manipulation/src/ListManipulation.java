import java.util.ArrayList;

public class ListManipulation {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Pomme");
        fruits.add("Banane");
        fruits.add("Fraise");
        fruits.add("Orange");

        System.out.println("ArrayList initiale: " +fruits);

        fruits.add("Mangue");
        System.out.println("Apres ajout de Mangue: " + fruits);

        fruits.remove("Banane");
        System.out.println("Apres suppression de Banane: " + fruits);

        String search = "Orange";
        if (fruits.contains(search)) {
            System.out.println(search + " est présent dans l'ArrayList.");
        } else {
            System.out.println(search + " n'est présent dans l'ArrayList.");
        }

        System.out.println("Tous les elements: ");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
