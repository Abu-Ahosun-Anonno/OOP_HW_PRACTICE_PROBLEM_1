public class Wallet_e {
    private static int counter = 1;
    private final int id;
    private double balance;
    private String lastWithdrawMode = "NONE";

    public Wallet_e() {
        this(0.0);
    }

    public Wallet_e(double initialBalance) {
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

    public static void addBonus(Wallet_e w, double amount) {
        if (w != null) w.deposit(amount);
    }

    public static void swap(Wallet_e a, Wallet_e b) {
        Wallet_e temp = a;
        a = b;
        b = temp;
    }

    public double getBalance() { return this.balance; }
    public int getId() { return this.id; }

    public static void main(String[] args) {
        Wallet_e w1 = new Wallet_e(500);
        Wallet_e w2 = new Wallet_e(1000);

        addBonus(w1, 100);
        System.out.println("w1 after bonus: " + w1.getBalance());

        swap(w1, w2);
        System.out.println("After swap in main -> w1 ID: " + w1.getId() + ", w2 ID: " + w2.getId());
    }
}