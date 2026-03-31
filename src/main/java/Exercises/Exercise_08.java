package Exercises;

public class Exercise_08 {
    public static void Solution() {
        String s1 = "Hello";
        String s2 = "World";

        System.out.println("Cách 1 - Dùng toán tử +:");
        System.out.println(" " + s1 + " " + s2 + " ");

        System.out.println();

        System.out.println("Cách 2 - Dùng concat():");
        System.out.println(" ".concat(s1).concat(" ").concat(s2).concat(" "));
    }
}
