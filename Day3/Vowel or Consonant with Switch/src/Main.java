import java.util.Scanner;

public static void main(String[] args) {

    Scanner in = new Scanner(System.in);

    System.out.print("Please enter a character: ");
    char ch = in.next().charAt(0);

    switch (Character.toLowerCase(ch)) {
        case 'a':
        case 'e':
        case 'i':
        case 'o':
        case 'u':
            System.out.println(ch + " is a vowel");
            break;
        default:
            System.out.println(ch + " is a consonant");
    }

    in.close();
}

