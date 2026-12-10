import java.util.*;

public class Ass8_7 {

    static class Student {
        private String name;
        private int mathScore;
        private int physicsScore;
        private int chemistryScore;

        public Student(String name, int mathScore, int physicsScore, int chemistryScore) {
            this.name = name;
            this.mathScore = mathScore;
            this.physicsScore = physicsScore;
            this.chemistryScore = chemistryScore;
        }

        public double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        public boolean hasPassed() {
            return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            students.add(new Student(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }

        for (Student s : students) {
            if (s.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", s.getName(), s.average());
            }
        }
        sc.close();
    }
}