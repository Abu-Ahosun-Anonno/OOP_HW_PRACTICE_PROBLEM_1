public class Wallet_a {
   static double deposit(double balance,double amount){
        return balance+amount;
    }
   static double withdraw(double balance,double amount){
        return balance-amount;
    }



    public static void main(String[] args){
double balance1=1000.0;
double balance2=500.0;
balance1=deposit(balance1,500);
balance2=withdraw(balance2,200);

        System.out.println("Final: wallet 1 = " + balance1 + ", wallet 2 = " + balance2);








    }
}
