public class D26DCE160_pr2_a3 {
    private int twoWheelers;    
    private int fourWheelers;   
    private final int twoCap;  
    private final int fourCap; 
    private static long revenue = 0; 
    
    public D26DCE160_pr2_a3(int twoCap, int fourCap) {
        this.twoCap = twoCap;
        this.fourCap = fourCap;
        this.twoWheelers = 0;
        this.fourWheelers = 0;
    }
    
    public void park(String type) {
        if (type.equals("two")) {
            if (twoWheelers < twoCap) {
                twoWheelers++;
                revenue = revenue + 20;
                System.out.println("Two-wheeler parked successfully. Fee: 20");
            } else {
                System.out.println("Full - No space for two-wheeler");
            }
        } else if (type.equals("four")) {
            if (fourWheelers < fourCap) {
                fourWheelers++;
                revenue = revenue + 40;
                System.out.println("Four-wheeler parked successfully. Fee: 40");
            } else {
                System.out.println("Full - No space for four-wheeler");
            }
        } else {
            System.out.println("Invalid vehicle type! Use 'two' or 'four'");
        }
    }
    
    public void leave(String type) {
        if (type.equals("two")) {
            if (twoWheelers > 0) {
                twoWheelers--;
                System.out.println("Two-wheeler left the parking lot");
            } else {
                System.out.println("No two-wheelers to leave");
            }
        } else if (type.equals("four")) {
            if (fourWheelers > 0) {
                fourWheelers--;
                System.out.println("Four-wheeler left the parking lot");
            } else {
                System.out.println("No four-wheelers to leave");
            }
        } else {
            System.out.println("Invalid vehicle type! Use 'two' or 'four'");
        }
    }
    
    public void displayStatus() {
        System.out.println("=== PARKING LOT STATUS ===");
        System.out.println("Two-wheelers: " + twoWheelers + " / " + twoCap);
        System.out.println("Four-wheelers: " + fourWheelers + " / " + fourCap);
        System.out.println("Total revenue: " + revenue);
        System.out.println();
    }
    
    public static long getRevenue() {
        return revenue;
    }
    
    public static void main(String[] args) {
        D26DCE160_pr2_a3 lot = new D26DCE160_pr2_a3(3, 2);
        
        System.out.println("=== PARKING LOT SIMULATION ===");
        System.out.println("Capacity: Two-wheelers=3, Four-wheelers=2");
        System.out.println();
        
        lot.displayStatus();

        System.out.println("--- Parking vehicles ---");
        lot.park("two");  
        lot.park("two");  
        lot.park("four"); 
        lot.park("two");  
        lot.park("two");  
        lot.park("four"); 
        lot.park("four"); 
        
        System.out.println();
        lot.displayStatus();
    
        System.out.println("--- Vehicles leaving ---");
        lot.leave("two"); 
        lot.leave("four");
        
        System.out.println();
        lot.displayStatus();
        
        System.out.println("--- Parking after some left ---");
        lot.park("two");    
        lot.park("four");   
        lot.park("four");   
        
        System.out.println();
        lot.displayStatus();
        
        System.out.println("=== FINAL SUMMARY ===");
        System.out.println("Total revenue collected: " + D26DCE160_pr2_a3.getRevenue());
        System.out.println("Total two-wheelers parked: " + lot.twoWheelers);
        System.out.println("Total four-wheelers parked: " + lot.fourWheelers);
        System.out.println("Total vehicles parked: " + (lot.twoWheelers + lot.fourWheelers));
    }
}