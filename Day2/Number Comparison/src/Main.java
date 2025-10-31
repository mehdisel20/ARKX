import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    System.out.print("Enter the first number: ");
    double num1 = in.nextDouble();

    System.out.print("Enter the second number: ");
    double num2 = in.nextDouble();

    if (num1 == num2) {
        System.out.println("Both numbers are equal.");
    } else if (num1 > num2) {
        System.out.println(num1 + " is greater than " + num2 + ".");
    } else {
        System.out.println(num1 + " is less than " + num2 + ".");
    }

}

