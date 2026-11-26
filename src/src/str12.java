package src;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class str12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        Pattern p = Pattern.compile(
                "\\s*(-?\\d+(?:\\.\\d+)?)\\s*([-+*/])\\s*(-?\\d+(?:\\.\\d+)?)\\s*");
        Matcher m = p.matcher(s);

        if (!m.matches()) {
            System.out.println("Invalid expression");
            return;
        }

        double a = Double.parseDouble(m.group(1));
        char op = m.group(2).charAt(0);
        double b = Double.parseDouble(m.group(3));
        double result;

        if (op == '/' && b == 0) {
            System.out.println("Division by zero");
            return;
        }

        switch (op) {
            case '+': result = a + b; break;
            case '-': result = a - b; break;
            case '*': result = a * b; break;
            default:  result = a / b; break;
        }

        if (result == Math.floor(result)) {
            System.out.println((long) result);
        } else {
            System.out.println(result);
        }
    }
}