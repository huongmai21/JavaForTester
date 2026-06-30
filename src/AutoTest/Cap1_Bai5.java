package AutoTest;

import java.util.Scanner;

public class Cap1_Bai5 {
    public static String firstLetters(String str) {
        String[] words = str.trim().split("\\s+");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            result += words[i].charAt(0);
            if (i != words.length - 1) result += " ";
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();
        System.out.println("Kết quả: " + firstLetters(input));
        sc.close();
    }
}