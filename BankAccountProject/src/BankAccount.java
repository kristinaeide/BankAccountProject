public class BankAccount {

    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // constructor() - initialize balance to zero
    public BankAccount() {
        balance = 0.0;
    }

    // deposit() - adds to existing balance
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be > 0");
            return;
        }
        balance += amount;
    }

    // withdrawal() - subtracts from existing balance
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be > 0");
            return;
        }
        balance -= amount;
    }

    // getters + setters (firstName, lastName, accountID)
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            System.out.println("First name rejected: cannot be blank");
            return;
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            System.out.println("Last name rejected: cannot be blank");
            return;
        }
        this.lastName = lastName.trim();
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        if (accountID <= 0) {
            System.out.println("Account ID rejected: must be a positive number");
            return;
        }
        this.accountID = accountID;
    }

    // getBalance() - getter to return the balance
    public double getBalance() {
        return balance;
    }

    // helper for child classes if needed
    protected void adjustBalance(double amount) {
        balance += amount;
    }

    // accountSummary() - prints all account information
    public void accountSummary() {
        System.out.println("================================");
        System.out.println("BANK ACCOUNT");
        System.out.println("Name      : " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Balance   : $%.2f%n", balance);
        System.out.println("================================");
    }
}

