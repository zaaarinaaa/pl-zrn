package src;

import java.util.Scanner;

public class str4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        int count = s.isEmpty() ? 0 : s.split("\\s+").length;
        System.out.println("Words = " + count);
    }
}