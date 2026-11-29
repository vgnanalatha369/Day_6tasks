public class BankAccount {

    private int accountId;
    private String customerName;
    private double balance;

    public BankAccount(int accountId, String customerName,
                       double balance) {

        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Getters
    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    // Setter
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Method to be overridden
    public double calculateInterest() {
        return 0;
    }

    public String getAccountType() {
        return "Bank Account";
    }
}