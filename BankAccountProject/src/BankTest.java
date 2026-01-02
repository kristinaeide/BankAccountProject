public class BankTest {

    public static void main(String[] args) {

        System.out.println("\n--- Test Case 1: AE account / normal activity ---");
        CheckingAccount acct1 = new CheckingAccount(0.013); // lucky 13
        acct1.setFirstName("A");
        acct1.setLastName("E");
        acct1.setAccountID(137); // lucky numbers 13 + 7
        acct1.deposit(700.00);   // lucky 7
        acct1.processWithdrawal(130.00); // lucky 13
        acct1.displayAccount();

        System.out.println("\n--- Test Case 2: AE account / overdraft test ---");
        CheckingAccount acct2 = new CheckingAccount(0.07); // lucky 7%
        acct2.setFirstName("A");
        acct2.setLastName("E");
        acct2.setAccountID(713); // flipped lucky numbers
        acct2.deposit(70.00);
        acct2.processWithdrawal(130.00); // forces overdraft
        acct2.displayAccount();

        System.out.println("\n--- Test Case 3: Validation checks ---");
        CheckingAccount acct3 = new CheckingAccount();
        acct3.setFirstName("");
        acct3.setLastName(" ");
        acct3.setAccountID(-7);
        acct3.deposit(0);
        acct3.processWithdrawal(-13);
        acct3.displayAccount();
    }
}
