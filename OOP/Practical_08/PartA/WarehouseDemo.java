class OutOfStockException extends Exception {private final int shortfall;OutOfStockException(int s){super("Out of stock, short by "+s);shortfall=s;}int getShortfall(){return shortfall;}}
class InvalidQuantityException extends Exception {InvalidQuantityException(){super("Quantity must be positive");}}
class Warehouse {int stock=10;void issue(String item,int q)throws OutOfStockException,InvalidQuantityException{if(q<=0)throw new InvalidQuantityException();if(q>stock)throw new OutOfStockException(q-stock);stock-=q;System.out.println("Issued "+q+" "+item);}}
public class WarehouseDemo {public static void main(String[] a){Warehouse w=new Warehouse();int[] qs={3,20,2,-1};for(int q:qs)try{w.issue("Pen",q);}catch(Exception e){System.out.println(e.getMessage());}}}
