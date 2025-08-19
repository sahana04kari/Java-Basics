class BankIntrestCalculator {
    static double rateOfInterest = 5.0; // Common for all accounts
    double balance;

    BankIntrestCalculator(double balance) {
        this.balance = balance;
    }

    double calculateInterest() {
        return (balance * rateOfInterest) / 100;
    }
}

public class BankInterestCalculator {
    public static void main(String[] args) {
        BankIntrestCalculator account1 = new BankIntrestCalculator(1000);
        BankIntrestCalculator account2 = new BankIntrestCalculator(2000);
        System.out.println("Interest for account 1: " + account1.calculateInterest());
        System.out.println("Interest for account 2: " + account2.calculateInterest());
    }
}
