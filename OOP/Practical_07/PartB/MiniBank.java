import java.lang.annotation.*;import java.lang.reflect.*;import java.util.*;
public class MiniBank {
    @Retention(RetentionPolicy.RUNTIME)@Target(ElementType.FIELD)@interface Id{}
    @Retention(RetentionPolicy.RUNTIME)@Target(ElementType.FIELD)@interface Positive{String message() default "must be > 0";}
    @Retention(RetentionPolicy.RUNTIME)@Target(ElementType.FIELD)@interface MaxLength{int value();}
    static class Account {@Id private final String accountNumber;@Positive private long balance;Account(String n,long b){accountNumber=n;balance=b;}}
    static class AnnotationValidator{
        static String[] validate(Object o){List<String> e=new ArrayList<>();for(Field f:o.getClass().getDeclaredFields())try{f.setAccessible(true);Object v=f.get(o);if(f.isAnnotationPresent(Positive.class)&&v instanceof Number n&&n.longValue()<=0)e.add(f.getAnnotation(Positive.class).message());if(f.isAnnotationPresent(MaxLength.class)&&v!=null&&v.toString().length()>f.getAnnotation(MaxLength.class).value())e.add("maximum length exceeded");}catch(Exception x){e.add(x.getMessage());}return e.toArray(new String[0]);}
    }
    public static void main(String[] args){for(String e:AnnotationValidator.validate(new Account("AC0001",-100)))System.out.println(e);for(String e:AnnotationValidator.validate(new Account("AC0002",100)))System.out.println(e);}
}
