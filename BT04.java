import java.util.Scanner;
import java.util.ArrayList;
// [ Giỏi ] Sắp xếp mảng cho các số chẵn đứng trước, số lẻ đứng sau
public class BT04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số phần tử của mảng: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Mảng không có phần tử");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Nhập giá trị các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        ArrayList<Integer> chan = new ArrayList<>();
        ArrayList<Integer> le = new ArrayList<>();

        for (int num : arr) {
            if (num % 2 == 0) {
                chan.add(num);
            } else {
                le.add(num);
            }
        }

        int index = 0;
        for (int num : chan) {
            arr[index++] = num;
        }
        for (int num : le) {
            arr[index++] = num;
        }

        // 4. In kết quả
        System.out.print("Mảng sau khi sắp xếp: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + (i == n - 1 ? "" : " "));
        }

        scanner.close();
    }
}