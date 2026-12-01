import java.lang.annotation.*;import java.lang.reflect.*;import java.util.*;
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) @interface NotBlank {}
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) @interface MaxLength {int value();}
class SignupForm {@NotBlank String name;@NotBlank @MaxLength(20) String email;SignupForm(String n,String e){name=n;email=e;}}
public class AnnotationDemo {
    static List<String> check(Object o)throws Exception{List<String> e=new ArrayList<>();for(Field f:o.getClass().getDeclaredFields()){f.setAccessible(true);Object v=f.get(o);if(f.isAnnotationPresent(NotBlank.class)&&(v==null||v.toString().isBlank()))e.add(f.getName()+" must not be blank");if(v!=null&&f.isAnnotationPresent(MaxLength.class)&&v.toString().length()>f.getAnnotation(MaxLength.class).value())e.add(f.getName()+" too long");}return e;}
    @Retention(RetentionPolicy.RUNTIME)@Target(ElementType.METHOD)@interface Run{}
    static class Tests {@Run void one(){System.out.println("test one");}@Run void two(){System.out.println("test two");}void skip(){System.out.println("skip");}}
    public static void main(String[] args)throws Exception{System.out.println(check(new SignupForm("","very-long-email-address@example.com")));int n=0;Tests t=new Tests();for(Method m:Tests.class.getDeclaredMethods())if(m.isAnnotationPresent(Run.class)){m.invoke(t);n++;}System.out.println("Methods run: "+n);}
}
