class Box<T>{private T value;Box(T v){value=v;}T get(){return value;}void set(T v){value=v;}}
class Pair<A,B>{A first;B second;Pair(A a,B b){first=a;second=b;}public String toString(){return first+" / "+second;}}
public class GenericDemo {
    static <T>T first(T[] a){return a[0];}
    static <N extends Number>double average(N[] a){double s=0;for(N x:a)s+=x.doubleValue();return s/a.length;}
    public static void main(String[] x){Box<String>b=new Box<>("Hello");System.out.println(b.get());System.out.println(new Pair<>("Riya",20));System.out.println(first(new Integer[]{10,20}));System.out.println(average(new Integer[]{10,20,30}));System.out.println(average(new Double[]{1.5,2.5}));}
}
