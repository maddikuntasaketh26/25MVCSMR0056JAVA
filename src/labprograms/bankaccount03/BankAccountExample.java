package labprograms.bankaccount03;

class BankAccount {
    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}


    public class BankAccountExample {
        public static void main(String[] args) {
            BankAccount b1 = new BankAccount();
            //setting valid balance
            b1.setBalance(5000);
            System.out.println("Balance:" + b1.getBalance());
            //trying to set negatrive balance
            b1.setBalance(-2000);
            System.out.println("Balance:" + b1.getBalance());
            //direct access is not allowed
            //b1.balance=-5000;



        }
    }
