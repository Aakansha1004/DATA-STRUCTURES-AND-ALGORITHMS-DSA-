public class NextDate {

    static boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }

    static boolean isValidDate(int d, int m, int y) {
        if (m < 1 || m > 12) return false;
        if (d < 1) return false;

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (m == 2 && isLeapYear(y)) {
            return d <= 29;
        }

        return d <= daysInMonth[m - 1];
    }

    static void nextDate(int d, int m, int y) {

        // Validation
        if (!isValidDate(d, m, y)) {
            System.out.println("Invalid Date");
            return;
        }

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (m == 2 && isLeapYear(y)) {
            daysInMonth[1] = 29;
        }

        // Day rollover
        if (d < daysInMonth[m - 1]) {
            d++;
        }
        // Month rollover
        else if (m < 12) {
            d = 1;
            m++;
        }
        // Year rollover (31 Dec)
        else {
            d = 1;
            m = 1;
            y++;
        }

        System.out.println("Next Date: " + d + "/" + m + "/" + y);
    }

    public static void main(String[] args) {
        nextDate(26, 1, 2026);
    }
}
