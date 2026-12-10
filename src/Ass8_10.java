import java.util.*;


public class Ass8_10 {

    static class Book {
        private String title;
        private String author;
        private int year;

        public Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        public int getYear() {
            return year;
        }

        @Override
        public String toString() {
            return title + " " + author + " " + year;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            // title can contain several words: the last word is the year,
            // the one before it is the author, everything else is the title
            String[] parts = sc.nextLine().trim().split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];
            StringBuilder title = new StringBuilder();
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) title.append(" ");
                title.append(parts[j]);
            }
            books.add(new Book(title.toString(), author, year));
        }

        for (Book b : books) {
            if (b.getYear() > 2000) {
                System.out.println(b);
            }
        }
        sc.close();
    }
}