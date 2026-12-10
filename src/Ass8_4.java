import java.util.*;


public class Ass8_4 {

    static class Temperature {
        private String city;
        private int value;

        public Temperature(String city, int value) {
            this.city = city;
            this.value = value;
        }

        public int getTemperature() {
            return value;
        }

        @Override
        public String toString() {
            return city + " " + value;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> records = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            records.add(new Temperature(sc.next(), sc.nextInt()));
        }

        // find the maximum temperature
        int max = Integer.MIN_VALUE;
        for (Temperature t : records) {
            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        // print every city that has the maximum
        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
        sc.close();
    }
}