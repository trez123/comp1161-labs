public class TestAccount {
    public static void main(String[] args){
        Account acct1;
        acct1 = new Account();
        acct1.deposit(100);
        acct1.withDraw(25);
        int acct1balance = acct1.getBalance();

        Account acct2 = new Account();
        acct2.deposit(25);
        int acct2balance = acct2.getBalance();
       
        System.out.println("Acct1 Balance: " + acct1balance);
        System.out.println("Acct2 Balance: " + acct2balance);
    }
}
