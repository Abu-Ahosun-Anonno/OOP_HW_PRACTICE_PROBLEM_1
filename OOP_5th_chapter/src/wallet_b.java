public class wallet_b {
    private double balance;

    public wallet_b() {
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: " + amount + "  New Balance: " + this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Withdrew: " + amount + "  New Balance: " + this.balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public static void main(String[] args) {
        wallet_b w1 = new wallet_b();
        w1.deposit(500);
        w1.withdraw(150);
        System.out.println("Final Balance: " + w1.getBalance());
    }
}