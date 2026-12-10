import java.util.*;

// Main class: demonstrates the Date class
public class Ass8_11 {

    static class Date implements Comparable<Date> {
        private int day;
        private int month;
        private int year;

        private static final String[] MONTH_NAMES = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };

        private static final String[] DAY_NAMES = {
                "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
        };

        // default constructor: January 1, 2000
        public Date() {
            this(1, 1, 2000);
        }

        public Date(int day, int month, int year) {
            if (!isValid(day, month, year)) {
                throw new IllegalArgumentException(
                        "Invalid date: " + day + "/" + month + "/" + year);
            }
            this.day = day;
            this.month = month;
            this.year = year;
        }

        // copy constructor
        public Date(Date other) {
            this(other.day, other.month, other.year);
        }

        public int getDay() { return day; }
        public int getMonth() { return month; }
        public int getYear() { return year; }

        private static boolean isLeapYear(int y) {
            return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        }

        private static int daysInMonth(int m, int y) {
            switch (m) {
                case 2:
                    return isLeapYear(y) ? 29 : 28;
                case 4: case 6: case 9: case 11:
                    return 30;
                default:
                    return 31;
            }
        }

        private static boolean isValid(int d, int m, int y) {
            if (y < 1 || y > 9999) return false;
            if (m < 1 || m > 12) return false;
            return d >= 1 && d <= daysInMonth(m, y);
        }

        public boolean isValidDate() {
            return isValid(day, month, year);
        }

        public boolean updateDate(int d, int m, int y) {
            if (!isValid(d, m, y)) {
                System.out.println("Error: cannot update, " + d + "/" + m + "/" + y
                        + " is not a valid date. Date stays " + this);
                return false;
            }
            this.day = d;
            this.month = m;
            this.year = y;
            return true;
        }

        // number of days from 1 January of year 1 (day 1) to this date
        private long toDays() {
            long y = year - 1;
            long days = y * 365 + y / 4 - y / 100 + y / 400;
            for (int m = 1; m < month; m++) {
                days += daysInMonth(m, year);
            }
            return days + day;
        }

        public String getDayOfWeek() {
            // 1 January of year 1 was a Monday
            int index = (int) ((toDays() - 1) % 7);
            return DAY_NAMES[index];
        }

        public long calculateDifference(Date otherDate) {
            return Math.abs(this.toDays() - otherDate.toDays());
        }

        public void printDate() {
            System.out.println(this);
        }

        @Override
        public int compareTo(Date other) {
            if (this.year != other.year) return Integer.compare(this.year, other.year);
            if (this.month != other.month) return Integer.compare(this.month, other.month);
            return Integer.compare(this.day, other.day);
        }

        @Override
        public String toString() {
            return MONTH_NAMES[month - 1] + " " + day + ", " + year;
        }
    }

    // creates a date or prints an error message, returns null on failure
    private static Date tryCreate(int d, int m, int y) {
        try {
            Date date = new Date(d, m, y);
            System.out.println("Created: " + date);
            return date;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Creating valid and invalid dates ===");
        Date d1 = tryCreate(1, 1, 2023);
        Date d2 = tryCreate(29, 2, 2024);   // leap year - valid
        tryCreate(29, 2, 2023);             // not a leap year - invalid
        tryCreate(31, 4, 2023);             // April has 30 days - invalid
        tryCreate(15, 13, 2023);            // month 13 - invalid
        Date d3 = tryCreate(25, 12, 2022);
        Date d4 = tryCreate(10, 6, 2023);

        System.out.println();
        System.out.println("=== Validity check ===");
        System.out.println(d1 + " is valid: " + d1.isValidDate());

        System.out.println();
        System.out.println("=== Updating a date ===");
        Date updated = new Date(d1);
        System.out.print("Before update: ");
        updated.printDate();
        updated.updateDate(15, 8, 2023);
        System.out.print("After valid update: ");
        updated.printDate();
        updated.updateDate(30, 2, 2023);    // invalid, date must not change

        System.out.println();
        System.out.println("=== Day of the week ===");
        System.out.println(d1 + " -> " + d1.getDayOfWeek());
        System.out.println(d2 + " -> " + d2.getDayOfWeek());
        System.out.println(d3 + " -> " + d3.getDayOfWeek());

        System.out.println();
        System.out.println("=== Difference between dates ===");
        System.out.println("Between " + d1 + " and " + d2 + ": "
                + d1.calculateDifference(d2) + " days");
        System.out.println("Between " + d3 + " and " + d4 + ": "
                + d3.calculateDifference(d4) + " days");

        System.out.println();
        System.out.println("=== Sorting with Collections.sort() ===");
        List<Date> dates = new ArrayList<>();
        dates.add(d4);
        dates.add(d2);
        dates.add(updated);
        dates.add(d3);
        dates.add(d1);
        dates.add(new Date(1, 6, 2023));

        System.out.println("Before sorting:");
        for (Date d : dates) d.printDate();

        Collections.sort(dates);

        System.out.println("After sorting (year, then month, then day):");
        for (Date d : dates) d.printDate();
    }
}