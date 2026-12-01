import java.util.*;
class ItemService{private final List<String> items=new ArrayList<>();void add(String s){if(s==null||s.isBlank())throw new IllegalArgumentException("Invalid item");items.add(s);}int count(){return items.size();}}
public class LayeredApp{public static void main(String[]a){ItemService s=new ItemService();s.add("Java");s.add("OOP");System.out.println("Count="+s.count());try{s.add("");}catch(IllegalArgumentException e){System.out.println(e.getMessage());}}}
