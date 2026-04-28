// Create a class BankAccount with calculateInterest().
// Override it in SavingsAccount and CurrentAccount.
// Demonstrate polymorphism.


class BankAccount {
    public void calculateInterest() {
        System.out.println("Generic interest calculation for Bank Account");
    }
}


class SavingsAccount extends BankAccount {
    @Override
    public void calculateInterest() {
        System.out.println("Savings Account: Interest calculated at 5%");
    }
}


class CurrentAccount extends BankAccount {
    @Override
    public void calculateInterest() {
        System.out.println("Current Account: No interest applied");
    }
}

public class Inherit_Poly_5 {
    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount();
        BankAccount acc2 = new CurrentAccount();

        acc1.calculateInterest();
        acc2.calculateInterest();
    }
}
