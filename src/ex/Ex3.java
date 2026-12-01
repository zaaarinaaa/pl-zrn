import java.util.*;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        List<Integer> first = new ArrayList<>();
        List<Integer> second = new ArrayList<>();
        for (int i = 0; i < n; i++) first.add(sc.nextInt());
        for (int i = 0; i < m; i++) second.add(sc.nextInt());

        first.addAll(second);
        for (int x : first) System.out.print(x + " ");
    }
}