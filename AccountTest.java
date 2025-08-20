public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1000;
        sa0001.balance += sa0001.calcInterest();
        sa0001.name = "Damien";
        sa0001.interestRate = 0.02;
        sa0001.displayCustomer();
        sa0001.deposit(1000);

        // Uji withdraw
        sa0001.withdraw(500); // penarikan valid
        sa0001.withdraw(-200); // penarikan negatif
        sa0001.withdraw(5000); // penarikan melebihi saldo

        System.out.println("----------------------------");

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.balance += sa0002.calcInterest();
        sa0002.name = "Bill";
        sa0002.interestRate = 0.03;
        sa0002.displayCustomer();
        sa0002.deposit(800);

        // Uji withdraw
        sa0002.withdraw(1000);
    } // end method main
} // end class AccountTest