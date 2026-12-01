import java.util.*;
class DivideByZeroException extends Exception {DivideByZeroException(){super("Cannot divide by zero");}}
public class GuardedCalculator {
    static double calc(double a,double b,char op)throws DivideByZeroException{if(op=='/'&&b==0)throw new DivideByZeroException();return switch(op){case '+'->a+b;case '-'->a-b;case '*'->a*b;case '/'->a/b;default->throw new IllegalArgumentException("Unknown operator");};}
    public static void main(String[] args){Scanner s=new Scanner(System.in);boolean ok=false;while(!ok){try{System.out.print("a b operator: ");double a=s.nextDouble(),b=s.nextDouble();char op=s.next().charAt(0);System.out.println("Result="+calc(a,b,op));ok=true;}catch(InputMismatchException e){System.out.println("Invalid number");s.nextLine();}catch(DivideByZeroException|IllegalArgumentException e){System.out.println(e.getMessage());}finally{System.out.println("Attempt logged.");}}s.close();}
}
