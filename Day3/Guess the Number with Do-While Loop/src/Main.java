public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    Random random = new Random();

    int numberToGuess = random.nextInt(10) +1;
    int guess;

    System.out.println("Guess the number (between 1 and 10)!");

    do{
        System.out.println("Enter your guess: ");
        guess = in.nextInt();

        if (guess < numberToGuess){
            System.out.println("Too low ! Try again.");
        } else if (guess > numberToGuess) {
            System.out.println("Too high ! Try again.");
        } else {
            System.out.println("It's correct , very good !");
        }
    } while (guess != numberToGuess);

}