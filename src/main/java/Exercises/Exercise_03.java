package Exercises;

public class Exercise_03 {
    public static void Solution() {
        String s = "Hello World";

        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'l') {
                count++;
            }
        }

        System.out.println("Có " + count + " chữ 'l' trong chuỗi.");
    }
}
