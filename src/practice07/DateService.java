package practice07;

public class DateService {
    private int day;
    private int month;
    private int year;

    public DateService(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
        normalizeDate();
    }

    public void add(int days) {
        add(days, 0, 0);
    }

    public void add(int days, int months) {
        add(days, months, 0);
    }

    public void add(int days, int months, int years) {
        this.day += days;
        this.month += months;
        this.year += years;
        normalizeDate();
    }

    private void normalizeDate() {
        while (this.day > 30) {
            this.day -= 30;
            this.month += 1;
        }
        while (this.day < 1) {
            this.month -= 1;
            this.day += 30;
        }

        while (this.month > 12) {
            this.month -= 12;
            this.year += 1;
        }
        while (this.month < 1) {
            this.year -= 1;
            this.month += 12;
        }
    }

    public void printDate() {
        System.out.printf("%02d.%02d.%04d%n", day, month, year);
    }
}
