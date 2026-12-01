public class D26DCE160_pr1_a1 {

    private String title;
    private int seatsAvailable;
    private final int capacity;
    private static int totalBooked = 0;

    public D26DCE160_pr1_a1(String title, int capacity) {
        this.title = title;
        this.capacity = capacity;
        this.seatsAvailable = capacity;
    }

    public D26DCE160_pr1_a1(String title) {
        this(title, 100);
    }

    public boolean book(int n) {
        if (n <= seatsAvailable) {
            seatsAvailable = seatsAvailable - n;
            totalBooked = totalBooked + n;
            return true;
        } else {
            return false;
        }
    }

    public void cancel(int n) {
        seatsAvailable = seatsAvailable + n;

        if (seatsAvailable > capacity) {
            seatsAvailable = capacity;
        }
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public static int getTotalBooked() {
        return totalBooked;
    }

    public static void main(String[] args) {

        D26DCE160_pr1_a1 show1 =
                new D26DCE160_pr1_a1("Avengers", 50);

        D26DCE160_pr1_a1 show2 =
                new D26DCE160_pr1_a1("Titanic");

        System.out.println("=== SHOW 1: Avengers (Capacity: 50) ===");
        System.out.println("Initial seats available: "
                + show1.getSeatsAvailable());
        System.out.println();

        System.out.println("Booking 30 seats...");
        boolean result = show1.book(30);
        System.out.println("Booking successful? " + result);
        System.out.println("Seats available now: "
                + show1.getSeatsAvailable());
        System.out.println();

        System.out.println("Booking 25 more seats...");
        result = show1.book(25);
        System.out.println("Booking successful? " + result);
        System.out.println("Seats available now: "
                + show1.getSeatsAvailable());
        System.out.println();

        System.out.println("Cancelling 5 seats...");
        show1.cancel(5);
        System.out.println("Seats available now: "
                + show1.getSeatsAvailable());
        System.out.println();

        System.out.println("Booking 20 seats...");
        result = show1.book(20);
        System.out.println("Booking successful? " + result);
        System.out.println("Seats available now: "
                + show1.getSeatsAvailable());
        System.out.println();

        System.out.println("=== SHOW 2: Titanic (Capacity: 100) ===");
        System.out.println("Initial seats available: "
                + show2.getSeatsAvailable());
        System.out.println();

        System.out.println("Booking 80 seats...");
        result = show2.book(80);
        System.out.println("Booking successful? " + result);
        System.out.println("Seats available now: "
                + show2.getSeatsAvailable());
        System.out.println();

        System.out.println("Cancelling 30 seats...");
        show2.cancel(30);
        System.out.println("Seats available now: "
                + show2.getSeatsAvailable());
        System.out.println();

        System.out.println("Cancelling 100 seats (more than capacity)...");
        show2.cancel(100);
        System.out.println("Seats available now: "
                + show2.getSeatsAvailable());
        System.out.println();

        System.out.println("=== FINAL SUMMARY ===");
        System.out.println("Total seats booked across all shows: "
                + D26DCE160_pr1_a1.getTotalBooked());
    }
}