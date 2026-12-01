class Counter {int n;void inc(){n++;}synchronized void syncInc(){n++;}}
class SeatBooking {int seats=5;boolean book(){if(seats<=0)return false;try{Thread.sleep(1);}catch(Exception e){}seats--;return true;}synchronized boolean syncBook(){if(seats<=0)return false;seats--;return true;}}
public class ThreadDemo {
    public static void main(String[] a)throws Exception{
        Counter c=new Counter();Thread[] t=new Thread[10];for(int i=0;i<10;i++){t[i]=new Thread(()->{for(int j=0;j<1000;j++)c.inc();});t[i].start();}for(Thread x:t)x.join();System.out.println("Race counter="+c.n);
        Counter d=new Counter();for(int i=0;i<10;i++){t[i]=new Thread(()->{for(int j=0;j<1000;j++)d.syncInc();});t[i].start();}for(Thread x:t)x.join();System.out.println("Sync counter="+d.n);
        SeatBooking s=new SeatBooking();int[] ok={0};for(int i=0;i<10;i++){t[i]=new Thread(()->{if(s.book())synchronized(ok){ok[0]++;}});t[i].start();}for(Thread x:t)x.join();System.out.println("Unsync bookings="+ok[0]);
        SeatBooking q=new SeatBooking();ok[0]=0;for(int i=0;i<10;i++){t[i]=new Thread(()->{if(q.syncBook())synchronized(ok){ok[0]++;}});t[i].start();}for(Thread x:t)x.join();System.out.println("Sync bookings="+ok[0]);
    }
}
