public class Wallet_d {
    private static int counter = 1;
    private final int id;
    private double balance;
    private String lastWithdrawMode = "NONE";

    public Wallet_d() {
        this(0.0);
    }

    public Wallet_d(double initialBalance) {
        this.id = counter++;
        this.balance = Math.max(0.0, initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            this.lastWithdrawMode = "NORMAL";
        }
    }

    public void withdraw(double amount, String mode) {
        if ((mode.equalsIgnoreCase("ATM") || mode.equalsIgnoreCase("ONLINE")) && amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            this.lastWithdrawMode = mode.toUpperCase();
        }
    }

    public String getLastWithdrawMode() { return this.lastWithdrawMode; }
    public double getBalance() { return this.balance; }
    public int getId() { return this.id; }

    public static void main(String[] args) {
        Wallet_d w = new Wallet_d(1000);
        w.withdraw(200);
        System.out.println("Balance: " + w.getBalance() + " | Mode: " + w.getLastWithdrawMode());
        w.withdraw(300, "ATM");
        System.out.println("Balance: " + w.getBalance() + " | Mode: " + w.getLastWithdrawMode());
    }
}