interface Transactable { void deposit(long amount) throws Exception; boolean withdraw(long amount) throws Exception; }
interface InterestBearing { double interestRate(); default double yearlyInterest(long balance){return balance*interestRate()/100.0;} default double monthlyInterest(long balance){return yearlyInterest(balance)/12.0;} }
@FunctionalInterface interface WithdrawRule { boolean allow(Account account,long amount); }
interface Premium {}
class Account implements Transactable,InterestBearing {
    private long balance; private final String accountNumber; private static int c;
    Account(String n,long b){accountNumber=n;balance=b;}
    public void deposit(long a){if(a>0)balance+=a;} public boolean withdraw(long a){if(a<=0||a>balance)return false;balance-=a;return true;}
    public double interestRate(){return 4;} public long getBalance(){return balance;} public String getAccountNumber(){return accountNumber;}
}
public class MiniBank {
    public static void main(String[] args) throws Exception {
        Account a=new Account("AC0001",5000);
        WithdrawRule anonymous=new WithdrawRule(){public boolean allow(Account x,long n){return n>0&&n<=x.getBalance();}};
        WithdrawRule lambda=(x,n)->n>0&&n<=x.getBalance();
        System.out.println(anonymous.allow(a,1000));System.out.println(lambda.allow(a,1000));
        System.out.println("Yearly interest="+a.yearlyInterest(a.getBalance()));
        System.out.println("Monthly interest="+a.monthlyInterest(a.getBalance()));
        a.deposit(500);System.out.println(a.getBalance());
    }
}
