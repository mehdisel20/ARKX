import java.util.Scanner;

public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
    System.out.println("Please enter your age:");

    int age = in.nextInt();

    if (age <= 0) {
        System.out.println("Invalid input");
    } else if (age <= 13) {
        System.out.println("Child");
    } else if (age < 19) {
        System.out.println("Teenager");
    } else {
        System.out.println("Adult");
    }

}

