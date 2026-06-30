package AutoTest;

import java.util.Scanner;

public class Cap2_Bai1 {
    public static double calculateTax(double income) {
        double tax = 0;
        double[] thresholds = {5, 10, 18, 32, 52, 80};
        double[] rates = {0.05, 0.10, 0.15, 0.20, 0.25, 0.30, 0.35};

        double previous = 0;
        for (int i = 0; i < thresholds.length; i++) {
            if (income > thresholds[i]) {
                tax += (thresholds[i] - previous) * rates[i];
                previous = thresholds[i];
            } else {
                tax += (income - previous) * rates[i];
                return tax;
            }
        }
        tax += (income - previous) * rates[6];
        return tax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập thu nhập hàng năm (triệu đồng): ");
        double income = sc.nextDouble();
        System.out.println("Số thuế phải trả: " + calculateTax(income) + " triệu đồng");
        sc.close();
    }
}