interface Urgent {}
class UrgentEmail implements Urgent {void send(String m){System.out.println("URGENT EMAIL: "+m);}}
public class UrgentDemo {public static void main(String[] a){UrgentEmail e=new UrgentEmail();e.send("Alert");e.send("Alert again");}}
