public class Account {
    private int balance;
    public int getBalance(){
        return balance;
    }

    public void deposit(int amount){
        balance += amount;
    }

    public void withDraw(int amount){
        balance -= amount;
    }
}


