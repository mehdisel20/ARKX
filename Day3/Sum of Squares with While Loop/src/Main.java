public static void main(String[] args) {
    int i = 1;
    int sum = 0;

    while (i <= 5) {
        sum += i * i;
        i++;
    }
    System.out.println("the sum of the squares of numbers from 1 to 5 is: " + sum);
}