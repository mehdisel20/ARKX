import java.util.Scanner;

public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.println("Please enter a positive number : ");

    int number = in.nextInt();

    int factorial = 1;
    for(int i = 1; i <= number ; i++){
        factorial *= i;
    }

    System.out.println("The factorial of " + number + " is : " + factorial);
}