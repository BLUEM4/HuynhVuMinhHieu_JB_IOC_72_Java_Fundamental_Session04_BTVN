import java.util.Scanner;
// [ Khá ] Tính Tổng Các Số Chẵn và Tổng Các Số Lẻ Trong Mảng 2 Chiều
public class BT02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số hàng của mảng: ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số cột của mảng: ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Phần tử [%d][%d]: ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Tính tổng số chẵn và số lẻ
        int sumEven = 0;
        int sumOdd = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] % 2 == 0) {
                    sumEven += matrix[i][j]; // Cộng dồn số chẵn
                } else {
                    sumOdd += matrix[i][j];  // Cộng dồn số lẻ
                }
            }
        }

        // 4. Hiển thị kết quả
        System.out.println("Tổng các số chẵn: " + sumEven);
        System.out.println("Tổng các số lẻ: " + sumOdd);

        scanner.close();
    }
}