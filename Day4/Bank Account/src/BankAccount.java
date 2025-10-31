public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println(amount + " deposited successfully.");
        } else {
            System.out.println("deposit amount must be positive");
        }

    }

    public void withdraw(double amount){
        if(amount > balance){
            System.out.println("insuffisant balance");
        } else if (amount <=0) {
            System.out.println("withdraw amount must be positive");
        } else {
            balance -= amount;
            System.out.println(amount + " withdraw successfully");
        }
    }

    public double getBalance(){
        return balance;
    }


    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456789" , 500.0);

        account.deposit(200);
        account.withdraw(100);
        account.withdraw(700);
        System.out.println("Final balance: $" + account.getBalance());
    }
}
