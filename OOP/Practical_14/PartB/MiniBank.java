import java.io.*;import java.nio.file.*;import java.lang.annotation.*;import java.lang.reflect.*;import java.util.*;import java.util.concurrent.*;
public class MiniBank {
    // ---------- Model ----------
    static class BankException extends Exception{BankException(String m){super(m);}}
    static class InsufficientFundsException extends BankException{final long shortfall;InsufficientFundsException(long s){super("Insufficient funds; short by "+s);shortfall=s;}}
    static class InvalidAmountException extends BankException{InvalidAmountException(){super("Amount must be positive");}}
    @Retention(RetentionPolicy.RUNTIME)@Target(ElementType.FIELD)@interface Id{}
    static class Account implements Serializable,Comparable<Account>{
        private static final long serialVersionUID=1L;
        @Id private final String accountNumber;private final String ownerName;private long balance;
        Account(String n,String o,long b){accountNumber=n;ownerName=o;balance=b;}
        synchronized void deposit(long a)throws InvalidAmountException{if(a<=0)throw new InvalidAmountException();balance+=a;}
        synchronized void withdraw(long a)throws BankException{if(a<=0)throw new InvalidAmountException();if(a>balance)throw new InsufficientFundsException(a-balance);balance-=a;}
        synchronized void transferTo(Account to,long a)throws BankException{Account first=this.accountNumber.compareTo(to.accountNumber)<0?this:to;Account second=first==this?to:this;synchronized(first){synchronized(second){withdraw(a);to.deposit(a);}}}
        public int compareTo(Account a){return accountNumber.compareTo(a.accountNumber);}String id(){return accountNumber;}String owner(){return ownerName;}synchronized long balance(){return balance;}
        public String toString(){return accountNumber+" | "+ownerName+" | "+balance;}
    }
    // ---------- Repository ----------
    static class Repository<T>{private final Map<String,T> map=new ConcurrentHashMap<>();T save(T e){map.put(id(e),e);return e;}T findById(String id){return map.get(id);}ArrayList<T> findAll(){return new ArrayList<>(map.values());}
        private String id(T e){try{for(Field f:e.getClass().getDeclaredFields())if(f.isAnnotationPresent(Id.class)){f.setAccessible(true);return String.valueOf(f.get(e));}throw new IllegalArgumentException("No @Id");}catch(Exception x){throw new RuntimeException(x);}}}
    // ---------- Persistence ----------
    static class StatePersister{static void save(Collection<Account>a,Path f)throws Exception{Files.createDirectories(f.getParent());try(ObjectOutputStream o=new ObjectOutputStream(Files.newOutputStream(f))){o.writeObject(new ArrayList<>(a));}}static ArrayList<Account>load(Path f)throws Exception{if(!Files.exists(f))return new ArrayList<>();try(ObjectInputStream i=new ObjectInputStream(Files.newInputStream(f))){return (ArrayList<Account>)i.readObject();}}}
    static class TransactionLog{static void append(Path f,String s)throws Exception{Files.createDirectories(f.getParent());Files.writeString(f,s+System.lineSeparator(),StandardOpenOption.CREATE,StandardOpenOption.APPEND);}}
    // ---------- Service ----------
    static class BankService{
        final Repository<Account> repo;final Path log=Path.of("data","transactions.log");
        BankService(Repository<Account>r){repo=r;}
        Account openAccount(String owner,long opening)throws Exception{if(owner==null||owner.isBlank()||opening<0)throw new IllegalArgumentException("Invalid account data");String id=String.format("AC%04d",repo.findAll().size()+1);Account a=new Account(id,owner,opening);repo.save(a);TransactionLog.append(log,"OPEN "+id+" "+opening);return a;}
        void deposit(String id,long amount)throws Exception{Account a=require(id);a.deposit(amount);TransactionLog.append(log,"DEPOSIT "+id+" "+amount);}
        void withdraw(String id,long amount)throws Exception{Account a=require(id);a.withdraw(amount);TransactionLog.append(log,"WITHDRAW "+id+" "+amount);}
        void transfer(String from,String to,long amount)throws Exception{Account a=require(from),b=require(to);a.transferTo(b,amount);TransactionLog.append(log,"TRANSFER "+from+" "+to+" "+amount);}
        Account require(String id)throws BankException{Account a=repo.findById(id);if(a==null)throw new BankException("Account not found: "+id);return a;}
        String statement(String id)throws Exception{return require(id).toString();}
        void listAccounts(){repo.findAll().stream().sorted().forEach(System.out::println);}
    }
    // ---------- Processor ----------
    static class TransactionProcessor{ExecutorService pool=Executors.newFixedThreadPool(4);void submit(Runnable r){pool.execute(r);}void stop()throws InterruptedException{pool.shutdown();pool.awaitTermination(10,TimeUnit.SECONDS);}}
    static void report()throws Exception{Path p=Path.of("data","transactions.log");long dep=0,with=0; if(Files.exists(p))for(String s:Files.readAllLines(p)){String[] x=s.split("\\s+");try{if(x[0].equals("DEPOSIT"))dep+=Long.parseLong(x[2]);if(x[0].equals("WITHDRAW"))with+=Long.parseLong(x[2]);}catch(Exception ignored){}}System.out.println("Report: deposits="+dep+", withdrawals="+with+", net="+(dep-with));}
    // ---------- UI ----------
    public static void main(String[] args)throws Exception{
        Repository<Account> repo=new Repository<>();for(Account a:StatePersister.load(Path.of("data","accounts.dat")))repo.save(a);
        BankService bank=new BankService(repo);Scanner sc=new Scanner(System.in);boolean run=true;
        System.out.println("=== MiniBank Final ===");
        while(run){
            System.out.println("\n1 Open Account\n2 Deposit\n3 Withdraw\n4 Transfer\n5 Statement\n6 List Accounts\n7 Report\n8 Concurrent Deposit Demo\n9 Exit");
            System.out.print("Choice: ");String ch=sc.nextLine();
            try{
                switch(ch){
                    case "1"->{System.out.print("Owner: ");String o=sc.nextLine();System.out.print("Opening balance: ");long b=Long.parseLong(sc.nextLine());System.out.println("Created: "+bank.openAccount(o,b));}
                    case "2"->{System.out.print("Account: ");String id=sc.nextLine();System.out.print("Amount: ");bank.deposit(id,Long.parseLong(sc.nextLine()));System.out.println("Deposit successful");}
                    case "3"->{System.out.print("Account: ");String id=sc.nextLine();System.out.print("Amount: ");bank.withdraw(id,Long.parseLong(sc.nextLine()));System.out.println("Withdrawal successful");}
                    case "4"->{System.out.print("From: ");String f=sc.nextLine();System.out.print("To: ");String t=sc.nextLine();System.out.print("Amount: ");bank.transfer(f,t,Long.parseLong(sc.nextLine()));System.out.println("Transfer successful");}
                    case "5"->{System.out.print("Account: ");System.out.println(bank.statement(sc.nextLine()));}
                    case "6"->bank.listAccounts();
                    case "7"->report();
                    case "8"->{if(repo.findAll().isEmpty()){System.out.println("Open an account first.");break;}Account a=repo.findAll().get(0);TransactionProcessor p=new TransactionProcessor();for(int i=0;i<10;i++)p.submit(()->{try{a.deposit(100);}catch(Exception e){}});p.stop();System.out.println("Concurrent balance: "+a.balance());}
                    case "9"->run=false;
                    default->System.out.println("Invalid choice");
                }
            }catch(Exception e){System.out.println("Operation failed: "+e.getMessage());}
        }
        StatePersister.save(repo.findAll(),Path.of("data","accounts.dat"));System.out.println("Data saved. Goodbye.");sc.close();
    }
}
