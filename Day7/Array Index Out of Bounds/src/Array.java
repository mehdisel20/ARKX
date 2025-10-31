public class Array {
    public static void main(String[] args){
        try {
            int[] numbers = {10, 20, 30, 40, 50};

            System.out.println("Valeur a l'index 10: " + numbers[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Vous essayez d'accéder à un index qui n'existe pas dans le tableau !");
            System.out.println("Details: " + e.getMessage());
        }
    }
}
