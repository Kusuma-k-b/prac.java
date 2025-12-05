public class BankAccount {
    // Private fields
    private String accountNumber;
    private double balance;

    // Setter for account number
    public void setAccountNumber(String number) {
        this.accountNumber = number;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount > 0) {
            balance -= amount;
        } else {
            System.out.println("Withdraw amount must be positive.");
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }
     public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        acc.setAccountNumber("123456");
        acc.deposit(500.0);
        acc.withdraw(200.0);

        System.out.println("Account: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());
    }
}