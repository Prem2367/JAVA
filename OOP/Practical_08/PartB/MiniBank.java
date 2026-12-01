class BankException extends Exception{BankException(String m){super(m);}}
class InsufficientFundsException extends BankException{final long shortfall;InsufficientFundsException(long s){super("Insufficient funds; short by "+s);shortfall=s;}}
class AccountNotFoundException extends BankException{AccountNotFoundException(String m){super(m);}}
class InvalidAmountException extends BankException{InvalidAmountException(){super("Amount must be positive");}}
public class MiniBank {
    static class Account {
        private long balance;private final String number;Account(String n,long b){number=n;balance=b;}
        public synchronized void deposit(long a)throws InvalidAmountException{if(a<=0)throw new InvalidAmountException();balance+=a;}
        public synchronized void withdraw(long a)throws InsufficientFundsException,InvalidAmountException{if(a<=0)throw new InvalidAmountException();if(a>balance)throw new InsufficientFundsException(a-balance);balance-=a;}
        public void transfer(Account to,long a)throws BankException{try{withdraw(a);to.deposit(a);}catch(BankException e){throw e;}finally{System.out.println("Transfer attempt finished");}}
        long getBalance(){return balance;}
    }
    static class Resource implements AutoCloseable{public void close(){System.out.println("Resource closed");}}
    public static void main(String[] args){
        Account a=new Account("AC0001",1000);
        try{a.withdraw(5000);}catch(InsufficientFundsException e){System.out.println("Withdrawal failed: short by "+e.shortfall);}catch(InvalidAmountException e){System.out.println(e.getMessage());}finally{System.out.println("Balance="+a.getBalance());}
        try(Resource r=new Resource()){System.out.println("Using resource");}
    }
}
