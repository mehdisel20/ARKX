import java.util.Scanner;

public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
    System.out.print("Please enter the current hour (in 24-hour format): ");
    int hour = in.nextInt();

    if (hour < 0 || hour > 24) {
        System.out.println("Invalid hour");
    } else if (hour >= 6 && hour <= 11) {
        System.out.println("Good morning");
    } else if (hour >= 12 && hour <= 17) {
        System.out.println("Good afternoon");
    } else if (hour >= 18 && hour <= 22) {
        System.out.println("Good evening");
    } else {
        System.out.println("Good night");
    }

}

