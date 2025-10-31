import java.util.Scanner;

public static void main(String[] args) {

    Scanner in = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int number = in.nextInt();

    int i = 1;

    System.out.println("Multiplication table for " + number + ":");

    while (i <= 10) {
        System.out.println(number + " x " + i + " = " + (number * i));
        i++;
    }

    in.close();
}


