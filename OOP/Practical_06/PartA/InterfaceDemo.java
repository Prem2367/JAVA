interface Switchable { void on(); void off(); default void toggle(){on();} }
class Fan implements Switchable {boolean on;public void on(){on=true;System.out.println("Fan ON");}public void off(){on=false;System.out.println("Fan OFF");}}
class Light implements Switchable {boolean on;public void on(){on=true;System.out.println("Light ON");}public void off(){on=false;System.out.println("Light OFF");}}
@FunctionalInterface interface MaySwitch { boolean allow(String device,int hour); }
@FunctionalInterface interface Notifier { void send(String message); }
public class InterfaceDemo {
    public static void main(String[] args){
        Switchable[] d={new Fan(),new Light()};for(Switchable x:d)x.toggle();
        MaySwitch a=new MaySwitch(){public boolean allow(String device,int hour){return hour>=6&&hour<23;}};
        MaySwitch b=(device,hour)->hour>=8&&hour<22;
        System.out.println(a.allow("Fan",10));System.out.println(b.allow("Light",23));
        Notifier[] n={m->System.out.println("Email: "+m),m->System.out.println("SMS: "+m)};
        for(Notifier x:n)x.send("Hello");
    }
}
