public class Main {

    public static void main(String[] args) {

        Account standardAccount = new Account(1000000.00);

        System.out.println("Initial Account Balance: UGX " + standardAccount.getBalance());
        System.out.println("------------------------------------------------");

        // First transaction
        try {
            standardAccount.withdraw(15000000.00);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("------------------------------------------------");

        // Second transaction
        try {
            standardAccount.withdraw(40000000.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("------------------------------------------------");
        System.out.println("Final Account Balance: UGX " + standardAccount.getBalance());
    }
}