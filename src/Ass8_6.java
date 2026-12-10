import java.util.*;


public class Ass8_6 {

    static class Circle {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        public double area() {
            return Math.PI * radius * radius;
        }

        public double circumference() {
            return 2 * Math.PI * radius;
        }
    }

    // reads a number with either "." or "," as decimal separator
    static double nextNum(Scanner sc) {
        return Double.parseDouble(sc.next().replace(',', '.'));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Circle> circles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            circles.add(new Circle(nextNum(sc)));
        }

        for (Circle c : circles) {
            System.out.printf(Locale.US, "%.2f %.2f%n", c.area(), c.circumference());
        }
        sc.close();
    }
}