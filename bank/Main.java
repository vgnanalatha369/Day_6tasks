public class Main {

    public static void main(String[] args) {

        BankAccountDAO dao = new BankAccountDAO();

        // Creating Savings Account object
        BankAccount s1 = new SavingsAccount(
            101, "Ravi", 10000
        );

        // Creating Current Account object
        BankAccount c1 = new CurrentAccount(
            102, "Priya", 20000
        );

        // INSERT accounts
        dao.insertAccount(s1);
        dao.insertAccount(c1);

        // DISPLAY account details
        dao.displayAccount(101);
        dao.displayAccount(102);

        // DEPOSIT operation
        dao.deposit(101, 2000);

        // WITHDRAW operation
        dao.withdraw(102, 5000);

        // DISPLAY updated account details
        System.out.println("\nAfter Transactions:");

        dao.displayAccount(101);
        dao.displayAccount(102);
    }
}