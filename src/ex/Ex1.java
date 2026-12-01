import java.util.*;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(Math.max(0, sc.nextInt()));
        }
        for (int x : list) System.out.print(x + " ");
    }
}