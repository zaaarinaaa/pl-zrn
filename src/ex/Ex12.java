import java.util.*;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 != 0) odd.add(x);
            else even.add(x);
        }
        Collections.sort(odd);
        even.sort(Collections.reverseOrder());

        odd.addAll(even);
        for (int x : odd) System.out.print(x + " ");
    }
}