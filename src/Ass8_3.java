import java.util.*;


public class Ass8_3 {

    static class Rectangle {
        private int width;
        private int height;

        public Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        public int area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Rectangle> rectangles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            rectangles.add(new Rectangle(sc.nextInt(), sc.nextInt()));
        }

        for (Rectangle r : rectangles) {
            System.out.println(r.area());
        }
        sc.close();
    }
}