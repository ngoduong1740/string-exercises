package Exercises;

import java.util.Scanner;

public class Exercise_10 {
    static Scanner scanner = new Scanner(System.in);

    public static void Solution() {
        System.out.print("Nhập vào chuỗi: ");
        String s = scanner.nextLine();

        System.out.print("a. In ra màn hình String đảo ngược của S: ");
        reverseString(s);
        System.out.println();

        System.out.println("b. Đổi toàn bộ kí tự của S sang chữ Hoa: " + s.toUpperCase());

        System.out.println("c. Đổi toàn bộ kí tự của S sang chữ thường: " + s.toLowerCase());

        System.out.println("d. Đưa ra bảng tần số xuất hiện của các kí tự trong S: ");
        getCharacterFrequency(s);

        System.out.println("e. Trích ra chuỗi con của S từ kí tự thứ n đến thứ m của S:");
        getSubString(s);
    }

    public static void reverseString(String s) {
        for (int i = s.length() - 1; i >= 0; i--) {
            System.out.print(s.charAt(i));
        }
    }

    public static void getCharacterFrequency(String s) {
        int lengthS = s.length();

        System.out.println("+-----+-----+");

        for (int i = 0; i < lengthS; i++) {
            char currentChar = s.charAt(i);
            int index = i;
            int count = 1;

            if (s.indexOf(currentChar) < index) {
                continue;
            }

            while (index != lengthS - 1) {
                index = s.indexOf(currentChar, index + 1);

                if (index == -1) {
                    break;
                }
                count++;
            }

            System.out.println("| '" + currentChar + "' |  " + count + "  |");
            System.out.println("+-----+-----+");
        }
    }

    public static void getSubString(String s) {
        int lengthS = s.length();
        int n, m;

        while (true) {
            System.out.print("Nhập n (0-" + (lengthS - 1) + "): ");
            n = scanner.nextInt();

            System.out.print("Nhập m (" + n + "-" + (lengthS - 1) + "): ");
            m = scanner.nextInt();

            if (n < 0 || n >= lengthS || m < n) {
                System.out.println("Hãy nhập n và m trong giá trị cho phép!");
            } else {
                break;
            }
        }

        System.out.println("=> " + s.substring(n, m));
    }
}
