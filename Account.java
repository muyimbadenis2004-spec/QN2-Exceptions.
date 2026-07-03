public class Account {

    private double balance;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {

        System.out.println("Attempting to withdraw: UGX " + amount);

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Transaction Failed: Insufficient funds. Current balance is UGX " + balance);
        }

        balance -= amount;
        System.out.println("Withdrawal successful! New balance: UGX " + balance);
    }

    public double getBalance() {
        return balance;
    }
}