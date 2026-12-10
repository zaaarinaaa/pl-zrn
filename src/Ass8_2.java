import java.util.*;

public class Ass8_2 {

    static class Point {
        private double x;
        private double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double distance(Point p) {
            double dx = this.x - p.x;
            double dy = this.y - p.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    // reads a number with either "." or "," as decimal separator
    static double nextNum(Scanner sc) {
        return Double.parseDouble(sc.next().replace(',', '.'));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Point p1 = new Point(nextNum(sc), nextNum(sc));
        Point p2 = new Point(nextNum(sc), nextNum(sc));

        System.out.printf(Locale.US, "%.2f%n", p1.distance(p2));
        sc.close();
    }
}