public class CheckingAccount extends BankAccount {

    private double interestRate; // like 0.03 for 3%

    public CheckingAccount() {
        super();
        interestRate = 0.0;
    }

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        if (interestRate < 0) {
            System.out.println("Interest rate rejected: cannot be negative");
            return;
        }
        this.interestRate = interestRate;
    }

    // processWithdrawal() - allows overdraft + charges $30 fee if balance goes negative
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be > 0");
            return;
        }

        // do normal withdrawal first
        super.withdrawal(amount);

        // if negative, apply fee and print message
        if (getBalance() < 0) {
            super.withdrawal(30.0); // overdraft fee
            System.out.println("** Overdraft happened **");
            System.out.println("A $30 fee was added for overdrafting.");
            System.out.printf("Current balance (with fee): $%.2f%n", getBalance());
        } else {
            System.out.printf("Withdrawal ok. Current balance: $%.2f%n", getBalance());
        }
    }

    // displayAccount() - display all superclass attributes + interest rate
    public void displayAccount() {
        super.accountSummary();
        System.out.printf("Checking Interest Rate: %.2f%%%n", interestRate * 100);
        System.out.println();
    }
}
