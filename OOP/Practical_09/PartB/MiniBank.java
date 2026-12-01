class Account {private long balance;Account(long b){balance=b;}public void deposit(long a){long old=balance;Thread.yield();balance=old+a;}public synchronized void safeDeposit(long a){balance+=a;}public long getBalance(){return balance;}}
class AccountWorker implements Runnable{Account account;int times;long amount;AccountWorker(Account a,int t,long m){account=a;times=t;amount=m;}public void run(){for(int i=0;i<times;i++)account.deposit(amount);System.out.println(Thread.currentThread().getName()+" finished");}}
public class MiniBank {
    public static void main(String[] args)throws Exception{
        Account a=new Account(0);Thread[] ts=new Thread[10];for(int i=0;i<10;i++){ts[i]=new Thread(new AccountWorker(a,1000,1),"Worker-"+i);ts[i].start();}for(Thread t:ts)t.join();System.out.println("Before synchronization="+a.getBalance());
        Account b=new Account(0);for(int i=0;i<10;i++){final int id=i;ts[i]=new Thread(()->{for(int j=0;j<1000;j++)b.safeDeposit(1);System.out.println("Safe-"+id+" finished");});ts[i].start();}for(Thread t:ts)t.join();System.out.println("After synchronization="+b.getBalance());
    }
}
