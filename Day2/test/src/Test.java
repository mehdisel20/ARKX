import java.net.StandardSocketOptions;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Please enter your age : ");
        int age = in.nextInt();

        System.out.print("Do you have a student ID? (yes/no) : ");
        String studentInput = in.next().toLowerCase();
        boolean hasStudentId = studentInput.equals("yes");

        int price;

        if (age <= 12) {
            price = 5;
        } else if (age <=17) {
            price = 8;
        } else if (hasStudentId) {
            price = 10;
        }else {
            price = 15;
        }

        System.out.println("Your ticket price is: $" + price);


    }
}
