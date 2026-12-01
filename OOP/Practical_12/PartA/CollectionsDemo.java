import java.util.*;
public class CollectionsDemo {
    public static void main(String[] a){
        String text="java code java bank code java";Map<String,Integer> m=new HashMap<>();for(String s:text.split(" "))m.put(s,m.getOrDefault(s,0)+1);
        m.entrySet().stream().sorted((x,y)->Integer.compare(y.getValue(),x.getValue())).forEach(System.out::println);
        List<String> names=List.of("Riya","Amit","Riya","Neha","Amit");Set<String> seen=new LinkedHashSet<>(names);System.out.println("Unique="+seen.size());seen.stream().limit(3).forEach(System.out::println);
        Map<String,Integer> scores=Map.of("Riya",90,"Amit",95,"Neha",95);scores.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).forEach(System.out::println);
    }
}
