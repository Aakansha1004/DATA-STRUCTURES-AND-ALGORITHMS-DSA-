import java.util.Scanner;

public class DayOfWeek {

    // Check leap year (Gregorian rule)
    static boolean isLeapYear(int y) {
        return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
    }

    // Validate date
    static boolean isValidDate(int d, int m, int y) {
        if (y < 1900 || y > 2099)
            return false;
        if (m < 1 || m > 12)
            return false;

        int[] daysInMonth = {31, 28, 31, 30, 31, 30,
                             31, 31, 30, 31, 30, 31};

        if (m == 2 && isLeapYear(y))
            daysInMonth[1] = 29;

        if (d < 1 || d > daysInMonth[m - 1])
            return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        if (!isValidDate(d, m, y)) {
            System.out.println("Invalid Date");
            sc.close();
            return;
        }

        // 1 Jan 1900 was Monday
        String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
        };

        int totalDays = 0;

        // Count days from 1900 to previous year
        for (int year = 1900; year < y; year++) {
            totalDays += isLeapYear(year) ? 366 : 365;
        }

        // Days in months before current month
        int[] daysInMonth = {31, 28, 31, 30, 31, 30,
                             31, 31, 30, 31, 30, 31};

        if (isLeapYear(y))
            daysInMonth[1] = 29;

        for (int i = 0; i < m - 1; i++) {
            totalDays += daysInMonth[i];
        }

        // Add days of current month
        totalDays += (d - 1);

        // Print weekday
        System.out.println(days[totalDays % 7]);

        sc.close();
    }
}
