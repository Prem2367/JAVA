public class D26DCE160_pr2_a {
    
    private String location;
    private int temperature;
    private static final int MIN = 16;
    private static final int MAX = 30;
    private static int activeCount = 0;
    
    public D26DCE160_pr2_a(String location, int startTemp) {
        this.location = location;
        
        // Set temperature if within range, otherwise 22
        if (startTemp >= MIN && startTemp <= MAX) {
            this.temperature = startTemp;
        } else {
            this.temperature = 22;
        }
        
     
        activeCount++;
    }
    
    
    public D26DCE160_pr2_a(String location) {
        this(location, 22); // Calls the first constructor
    }
    
    //raise temp
    public void raise() {
        if (temperature < MAX) {
            temperature++;
        } else {
            System.out.println("Already at maximum (30)");
        }
    }
    
    // Lower temperature by 1 if possible
    public void lower() {
        if (temperature > MIN) {
            temperature--;
        } else {
            System.out.println("Already at minimum (16)");
        }
    }
    
    public int getTemperature() {
        return temperature;
    }
    
    public static int getActiveCount() {
        return activeCount;
    }
    
    public static void main(String[] args) {
        D26DCE160_pr2_a t1 = new D26DCE160_pr2_a("Living Room", 20);
        D26DCE160_pr2_a t2 = new D26DCE160_pr2_a("Bedroom");
        
        System.out.println("=== Raising temperature 10 times ===");
        for (int i = 0; i < 10; i++) {
            t1.raise();
            System.out.println("Living Room temperature: " + t1.getTemperature());
        }
        
        System.out.println();
        System.out.println("=== Lowering temperature 20 times ===");
        for (int i = 0; i < 20; i++) {
            t1.lower();
            System.out.println("Living Room temperature: " + t1.getTemperature());
        }
        
        System.out.println();
        System.out.println("Active thermostats: " + D26DCE160_pr2_a.getActiveCount());
    }
}