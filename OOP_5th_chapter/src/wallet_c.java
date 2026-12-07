public class wallet_c {
    private static int counter = 1;
    private final int id;
    private double balance;

    public wallet_c() {
        this(0.0);
    }

    public wallet_c(double initialBalance) {
        this.id = counter++;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0.0;
            System.out.println("Initial balance cannot be negative. Defaulted to 0.0.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("[Wallet #" + this.id + "] Deposited: " + amount + " | New Balance: " + this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("[Wallet #" + this.id + "] Withdrew: " + amount + " | New Balance: " + this.balance);
        } else {
            System.out.println("[Wallet #" + this.id + "] Invalid withdrawal amount or insufficient funds.");
        }
    }

    public int getId() {
        return this.id;
    }

    public double getBalance() {
        return this.balance;
    }

    public static void main(String[] args) {
        wallet_c w1 = new wallet_c();
        wallet_c w2 = new wallet_c(1000.0);

        w1.deposit(250);
        w2.withdraw(300);

        System.out.println("Wallet ID: " + w1.getId() + ", Final Balance: " + w1.getBalance());
        System.out.println("Wallet ID: " + w2.getId() + ", Final Balance: " + w2.getBalance());
    }
}