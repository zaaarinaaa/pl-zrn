import java.util.*;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        int n = sc.nextInt();
        int count = 0;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            double x = sc.nextDouble();
            if (x < 0) {
                count++;
                sum += x;
            }
        }
        System.out.printf(Locale.US, "%d %.2f%n", count, sum);
    }
}