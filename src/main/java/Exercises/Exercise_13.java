package Exercises;

import java.util.Scanner;

public class Exercise_13 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi a: ");
        String a = scanner.nextLine();
        System.out.print("Nhập chuỗi b: ");
        String b = scanner.nextLine();

        System.out.print("1. Dùng indexOf: ");
        if (a.indexOf(b) == -1) {
            System.out.println("Chuỗi b không phải là con của chuỗi a.");
        } else {
            System.out.println("Chuỗi b là con của chuỗi a.");
        }
        System.out.println();
        System.out.print("2. Dùng contains: ");
        if (a.contains(b)) {
            System.out.println("Chuỗi b là con của chuỗi a.");
        } else {
            System.out.println("Chuỗi b không phải là con của chuỗi a.");
        }
    }
}
