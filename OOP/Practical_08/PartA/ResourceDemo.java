class DemoResource implements AutoCloseable {DemoResource(){System.out.println("Open");}public void close(){System.out.println("Closed");}}
public class ResourceDemo {public static void main(String[] a){try(DemoResource r=new DemoResource()){throw new RuntimeException("Original error");}catch(RuntimeException e){System.out.println(e.getMessage());}}}
