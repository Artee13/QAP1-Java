public class Time {
    private int hour;
    private int minute;
    private int second;

    // Constructor
    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    // Getters
    public int getHour()   { return hour; }
    public int getMinute() { return minute; }
    public int getSecond() { return second; }

    // Setters
    public void setHour(int hour)       { this.hour = hour; }
    public void setMinute(int minute)   { this.minute = minute; }
    public void setSecond(int second)   { this.second = second; }

    public void setTime(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    // "hh:mm:ss" with leading zeros
    @Override
    public String toString() {
        String hh = String.format("%02d", hour);
        String mm = String.format("%02d", minute);
        String ss = String.format("%02d", second);
        return hh + ":" + mm + ":" + ss;
    }

    // Advance by 1 second and return this instance
    public Time nextSecond() {
        second++;
        if (second == 60) {
            second = 0;
            minute++;
            if (minute == 60) {
                minute = 0;
                hour++;
                if (hour == 24) {
                    hour = 0;
                }
            }
        }
        return this;
    }

    // Go back by 1 second and return this instance
    public Time previousSecond() {
        second--;
        if (second == -1) {
            second = 59;
            minute--;
            if (minute == -1) {
                minute = 59;
                hour--;
                if (hour == -1) {
                    hour = 23;
                }
            }
        }
        return this;
    }
}