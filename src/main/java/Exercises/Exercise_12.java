package Exercises;

import java.util.Scanner;

public class Exercise_12 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi a: ");
        String a = scanner.nextLine();
        System.out.print("Nhập chuỗi b: ");
        String b = scanner.nextLine();

        int value = a.compareTo(b);
        if (value > 0) {
            System.out.println("\"" + a + "\" lớn hơn \"" + b + "\".");
        } else if (value < 0) {
            System.out.println("\"" + b + "\" lớn hơn \"" + a + "\".");
        } else {
            System.out.println("\n" + a + "\" bằng \"" + b + "\".");
        }
    }
}
