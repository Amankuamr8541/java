class Account {
    private int accountNumber;
    private double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
class practice {

    public static boolean transfer(Account from, Account to, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return false;
        }

        if (from.withdraw(amount)) {
            to.deposit(amount);
            System.out.println("Transfer Successful!");
            return true;
        } else {
            System.out.println("Insufficient Balance");
            return false;
        }
    }
}
