public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name;

    public void deposit(int x) {
        balance += x;
    }// end method deposit

    // Method withdraw sesuai instruksi
    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Peringatan: jumlah penarikan tidak boleh negatif!");
        } else if (amount > balance) {
            System.out.println("Peringatan: saldo tidak cukup untuk melakukan penarikan!");
        } else {
            balance -= amount;
            System.out.println("Penarikan berhasil: " + amount);
            System.out.println("Saldo baru: " + balance);
        }
    } // end method withdraw

    public double calcInterest() {
        double interest = balance * interestRate;
        return interest;
    }// end method calcInterest

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate);
    } // end method displayCustomer
} // end class SavingsAccount
