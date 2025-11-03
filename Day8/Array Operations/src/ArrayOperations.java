import java.util.Arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        int [] numbers = { 10, 5, 8, 9 };

        System.out.println("Tableau original : " + Arrays.toString(numbers));

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("La somme est: " + sum);

        int max = numbers [0];
        int min = numbers [0];

        for (int num : numbers) {
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("Valeur maximale : " + max);
        System.out.println("Valeur minimale : " + min);

        int left = 0, right = numbers.length -1;
        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
            left++;
            right--;
        }

        System.out.println("Tableau inverse: " + Arrays.toString(numbers));
    }


}
