import java.util.*;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) words.add(sc.next());

        words.removeIf(w -> w.length() < 4);
        Collections.sort(words);
        System.out.println(String.join(" ", words));
    }
}