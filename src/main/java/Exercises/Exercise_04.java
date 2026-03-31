package Exercises;

public class Exercise_04 {
    public static void Solution() {
        String s = "Hello World";

        int firstIndex = -1;
        int lastIndex = -1;
        for (int i = 0; i < s.length(); i++) {
            boolean isHasChar = s.charAt(i) == 'l';
            if (isHasChar && firstIndex == -1) {
                firstIndex = i;
                lastIndex = i;
            } else if (isHasChar) {
                lastIndex = i;
            }
        }

        if (firstIndex == -1) {
            System.out.println("Chuỗi không có ký tự 'l'.");
        } else {
            System.out.println("Ký tự 'l' xuất hiện đầu tiên ở vị trí " + firstIndex + ".");
            System.out.println("Ký tự 'l' xuất hiện cuối cùng ở vị trí " + lastIndex + ".");
        }
    }
}
