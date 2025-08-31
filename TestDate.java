public class TestDate {
    public static void main(String[] args) {
        Date d1 = new Date(9, 8, 2025);
        System.out.println("Initial date: " + d1); // 09/08/2025

        // Show setters and getters
        d1.setDay(1);
        d1.setMonth(1);
        d1.setYear(2000);
        System.out.println("After setters: " + d1); // 01/01/2000

        // Use setDate
        d1.setDate(31, 12, 1999);
        System.out.println("After setDate: " + d1); // 31/12/1999

        System.out.println("Getters: day=" + d1.getDay() +
                ", month=" + d1.getMonth() +
                ", year=" + d1.getYear());
    }
}