public class TestTime {
    public static void main(String[] args) {
        
        Time t1 = new Time(0, 0, 0);
        Time t2 = new Time(0, 0, 0);

        
        t1.setHour(21);
        t1.setMinute(10);
        t1.setSecond(15);

        t2.setHour(10);
        t2.setMinute(20);
        t2.setSecond(25);

        
        System.out.println("Before change:");
        System.out.println("t1 = " + t1); // 21:10:15
        System.out.println("t2 = " + t2); // 10:20:25

        
        t1.nextSecond();       // -> 21:10:16
        t2.previousSecond();   // -> 10:20:24

        
        System.out.println("\nAfter change:");
        System.out.println("t1 = " + t1); // 21:10:16
        System.out.println("t2 = " + t2); // 10:20:24

        // Extra edge checks 
        Time edgeUp = new Time(23, 59, 59).nextSecond();
        Time edgeDown = new Time(0, 0, 0).previousSecond();
        System.out.println("\nEdge cases:");
        System.out.println("23:59:59 nextSecond -> " + edgeUp);   // 00:00:00
        System.out.println("00:00:00 previousSecond -> " + edgeDown); // 23:59:59
    }
}