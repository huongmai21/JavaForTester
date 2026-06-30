package AutoTest;


import java.util.Scanner;

public class Cap1_Bai3 {
    public static int sumEven(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên dương n: ");
        int n = sc.nextInt();
        System.out.println("Kết quả: " + sumEven(n));
        sc.close();
    }
}