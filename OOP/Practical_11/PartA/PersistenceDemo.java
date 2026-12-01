import java.io.*;
class Person implements Serializable{String name;transient String secret;Person(String n,String s){name=n;secret=s;}}
public class PersistenceDemo {public static void main(String[] a)throws Exception{Person[] p={new Person("Riya","hidden")};try(ObjectOutputStream o=new ObjectOutputStream(new FileOutputStream("people.dat"))){o.writeObject(p);}try(ObjectInputStream i=new ObjectInputStream(new FileInputStream("people.dat"))){Person[] q=(Person[])i.readObject();System.out.println(q[0].name+" secret="+q[0].secret);}}}
