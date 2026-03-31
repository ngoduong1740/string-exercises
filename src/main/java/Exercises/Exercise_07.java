package Exercises;

public class Exercise_07 {
    public static void Solution() {
        String s = "Hello World";

        for (int i = s.length() - 1; i >= 0; i--) {
            System.out.print(s.charAt(i));
        }
        System.out.println();
    }
}
