package Exercises;

import java.time.LocalDate;

public class Exercise_11 {
    public static void Solution() {
        System.out.println("Chuyển đổi String thành int trong java:");
        System.out.println(Integer.parseInt("123"));
        System.out.println();
        System.out.println("Chuyển đổi int thành String trong java:");
        System.out.println("" + 123);
        System.out.println();
        System.out.println("Chuyển đổi String thành long trong java:");
        System.out.println(Long.parseLong("3000000000"));
        System.out.println();
        System.out.println("Chuyển đổi long thành String trong java:");
        System.out.println("" + 3000000000L);
        System.out.println();
        System.out.println("Chuyển đổi String thành float trong java:");
        System.out.println(Float.parseFloat("30f"));
        System.out.println();
        System.out.println("Chuyển đổi float thành String trong java:");
        System.out.println("" + 30f);
        System.out.println();
        System.out.println("Chuyển đổi String thành double trong java:");
        System.out.println(Double.parseDouble("50.7"));
        System.out.println();
        System.out.println("Chuyển đổi double thành String trong java:");
        System.out.println("" + 50.7);
        System.out.println();
        System.out.println("Chuyển đổi String thành short trong java:");
        System.out.println(Short.parseShort("20000"));
        System.out.println();
        System.out.println("Chuyển đổi short thành String trong java:");
        System.out.println("" + 20000);
        System.out.println();
        System.out.println("Chuyển đổi String thành Date trong java:");
        System.out.println(LocalDate.parse("1999-12-12"));

    }
}
