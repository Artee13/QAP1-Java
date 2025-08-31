public class Date {
    private int day;
    private int month;
    private int year;

    // Constructor
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Getters
    public int getDay()   { return day; }
    public int getMonth() { return month; }
    public int getYear()  { return year; }

    // Setters
    public void setDay(int day)       { this.day = day; }
    public void setMonth(int month)   { this.month = month; }
    public void setYear(int year)     { this.year = year; }

    public void setDate(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    @Override
    public String toString() {
        // Ensure leading zeros: dd/mm/yyyy
        String dd = String.format("%02d", day);
        String mm = String.format("%02d", month);
        String yyyy = String.format("%04d", year);
        return dd + "/" + mm + "/" + yyyy;
    }
}