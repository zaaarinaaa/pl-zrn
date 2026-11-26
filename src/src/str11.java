package src;

import java.util.Scanner;

public class str11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] chars = sc.nextLine().toCharArray();
        boolean newWord = true;

        for (int i = 0; i < chars.length; i++) {
            if (Character.isWhitespace(chars[i])) {
                newWord = true;
            } else if (newWord) {
                chars[i] = Character.toUpperCase(chars[i]);
                newWord = false;
            }
        }
        System.out.println(new String(chars));
    }
}