package week2;
class bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(int a){
        if(this.amount>0){
        this.amount-=a;

    }}
}

public class bankexample {
    public static void main(String[] args) {
        bank obj = new bank();
        obj.deposit(200);
        obj.withdraw(500);
        obj.checkbalance();

    }
}
