package AutoTest;


import java.util.Scanner;

public class Cap1_Bai4 {
    public static int countWords(String str) {
        str = str.trim();
        if (str.isEmpty()) return 0;
        String[] words = str.split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();
        System.out.println("Số từ: " + countWords(input));
        sc.close();
    }
}