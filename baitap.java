package decision_marking;
import java.util.Scanner;
public class baitap {
    public static boolean isArmstrong(int n) {
            int temp = n;
            int sum = 0;

            // đếm số chữ số
            int k = String.valueOf(n).length();

            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, k);
                temp /= 10;
            }

            return sum == n;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập N: ");
            int N = sc.nextInt();

            System.out.println("Các số Armstrong từ 0 đến " + N + " là:");

            for (int i = 0; i <= N; i++) {
                if (isArmstrong(i)) {
                    System.out.print(i + " ");
                }
            }

            sc.close();
        }
    }

