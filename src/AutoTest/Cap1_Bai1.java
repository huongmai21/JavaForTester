package AutoTest;


import java.util.Scanner;

public class Cap1_Bai1 {
    public static String removeVowels(String str) {
        String result = "";
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (vowels.indexOf(c) == -1) {
                result += c;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();
        System.out.println("Kết quả: " + removeVowels(input));
        sc.close();
    }
}
