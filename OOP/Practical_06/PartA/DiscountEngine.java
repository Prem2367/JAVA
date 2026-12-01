import java.util.*;
import java.util.function.UnaryOperator;
public class DiscountEngine {
    public static void main(String[] args){
        List<Double> prices=List.of(100.0,250.0,500.0);
        Scanner sc=new Scanner(System.in);System.out.print("1=10% off, 2=20% off, 3=flat 50: ");int c=sc.nextInt();
        UnaryOperator<Double> rule=switch(c){case 1->p->p*.9;case 2->p->p*.8;default->p->Math.max(0,p-50);};
        prices.stream().map(rule::apply).forEach(System.out::println);sc.close();
    }
}
