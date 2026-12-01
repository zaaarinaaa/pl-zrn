import java.util.*;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);

        int[] res = new int[n];
        int left = 0, right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) res[left++] = a[i];
            else res[right--] = a[i];
        }

        StringBuilder sb = new StringBuilder();
        for (int x : res) sb.append(x).append(' ');
        System.out.println(sb.toString().trim());
    }
}