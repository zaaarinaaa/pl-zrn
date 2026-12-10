import java.util.*;


public class Ass8_9 {

    static class Employee {
        private String name;
        private double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }
    }

    // reads a number with either "." or "," as decimal separator
    static double nextNum(Scanner sc) {
        return Double.parseDouble(sc.next().replace(',', '.'));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Employee> employees = new ArrayList<>();
        double sum = 0;

        for (int i = 0; i < n; i++) {
            Employee e = new Employee(sc.next(), nextNum(sc));
            employees.add(e);
            sum += e.getSalary();
        }

        double average = sum / n;

        for (Employee e : employees) {
            if (e.getSalary() > average) {
                System.out.println(e.getName());
            }
        }
        sc.close();
    }
}