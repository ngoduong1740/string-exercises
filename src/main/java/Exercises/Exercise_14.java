package Exercises;

import java.util.Scanner;

public class Exercise_14 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi a: ");
        String a = scanner.nextLine();
        System.out.print("Nhập chuỗi b: ");
        String b = scanner.nextLine();

        if (!a.isEmpty() && a.equals(b)) {
            System.out.println("Chuỗi a bằng chuỗi b.");
        } else if (b.isEmpty()) {
            System.out.println("Chuỗi a bằng chuỗi b.");
        } else {
            System.out.println("Chuỗi a không bằng chuỗi b.");
        }
    }
}
