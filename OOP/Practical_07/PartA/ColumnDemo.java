import java.lang.annotation.*;import java.lang.reflect.*;
@Retention(RetentionPolicy.RUNTIME)@Target(ElementType.FIELD)@interface Column{String name();}
class UserRow {@Column(name="name")String name;@Column(name="age")int age;public String toString(){return name+" "+age;}}
public class ColumnDemo{public static void main(String[] a)throws Exception{String[] h={"name","age"};String[] d={"Riya","20"};UserRow u=new UserRow();for(Field f:UserRow.class.getDeclaredFields()){Column c=f.getAnnotation(Column.class);for(int i=0;i<h.length;i++)if(c!=null&&c.name().equals(h[i])){f.setAccessible(true);if(f.getType()==int.class)f.setInt(u,Integer.parseInt(d[i]));else f.set(u,d[i]);}}System.out.println(u);}}
