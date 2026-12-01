import java.util.*;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[][] p = new long[n][2];
        for (int i = 0; i < n; i++) {
            p[i][0] = sc.nextLong(); // координата
            p[i][1] = i + 1;         // исходный номер
        }
        Arrays.sort(p, Comparator.comparingLong(a -> a[0]));

        long best = Long.MAX_VALUE;
        long first = 0, second = 0;
        for (int i = 1; i < n; i++) {
            long d = p[i][0] - p[i - 1][0];
            if (d < best) {
                best = d;
                first = Math.min(p[i][1], p[i - 1][1]);
                second = Math.max(p[i][1], p[i - 1][1]);
            }
        }
        System.out.println(best);
        System.out.println(first + " " + second);
    }
}