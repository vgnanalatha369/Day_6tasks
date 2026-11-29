import java.sql.*;

public class BankAccountDAO {

    // INSERT account details
    public void insertAccount(BankAccount account) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Account created successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT account using ID
    public BankAccount getAccount(int accountId) {

        BankAccount account = null;

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM bank_accounts WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("accountType");

                if (type.equals("Savings")) {

                    account = new SavingsAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );

                } else if (type.equals("Current")) {

                    account = new CurrentAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );
                }
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return account;
    }

    // DEPOSIT money
    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount deposited successfully!");
            } else {
                System.out.println("Account not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WITHDRAW money
    public void withdraw(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount withdrawn successfully!");
            } else {
                System.out.println("Insufficient balance or account not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY account information
    public void displayAccount(int accountId) {

        BankAccount account = getAccount(accountId);

        if (account != null) {

            System.out.println("\n----- ACCOUNT DETAILS -----");

            System.out.println("Account ID: " +
                account.getAccountId());

            System.out.println("Customer Name: " +
                account.getCustomerName());

            System.out.println("Account Type: " +
                account.getAccountType());

            System.out.println("Balance: " +
                account.getBalance());

            System.out.println("Interest: " +
                account.calculateInterest());

        } else {
            System.out.println("Account not found!");
        }
    }
}