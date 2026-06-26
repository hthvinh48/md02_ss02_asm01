import java.util.Scanner;

public class Ss02Asm01 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhập vào 1 số nguyên dương: ");
            int num = Integer.parseInt(sc.nextLine());

            if (num <= 0) {
                System.out.println("Số nhập vào không hợp lệ");
                return;
            }

            int sum = 0;
            for (int i = 1; i <= num; i++) {
                sum += i;
            }

            System.out.println("Tổng các số từ 1 đến " + num + " là: " + sum);
        } catch (NumberFormatException e) {
            System.out.println("Giá trị nhập vào phải là số");
        }
    }
}