import java.util.*;

public class Ass8_1 {

    static class Student {
        private String name;
        private String surname;
        private int grade;

        public Student(String name, String surname, int grade) {
            this.name = name;
            this.surname = surname;
            this.grade = grade;
        }

        public int getGrade() {
            return grade;
        }

        @Override
        public String toString() {
            return name + " " + surname + " " + grade;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String surname = sc.next();
            int grade = sc.nextInt();
            students.add(new Student(name, surname, grade));
        }

        for (Student s : students) {
            if (s.getGrade() > 75) {
                System.out.println(s);
            }
        }
        sc.close();
    }
}