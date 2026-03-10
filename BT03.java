import java.util.Scanner;
// [ Giỏi ] Sắp Xếp Mảng Giảm Dần và Tìm Kiếm Số
public class BT03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        // Sắp xếp chọn (Selection Sort) - Giảm dần
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            // Hoán đổi
            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }

        // In mảng sau khi sắp xếp
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        System.out.print("Nhập số cần tìm: ");
        int target = scanner.nextInt();

        // Tìm kiếm tuyến tính
        int linearPos = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                linearPos = i;
                break;
            }
        }
        System.out.println("Tìm kiếm tuyến tính: Số " + target + (linearPos != -1 ? " có tại vị trí " + linearPos : " không tồn tại"));

        // Tìm kiếm nhị phân
        int binaryPos = -1;
        int left = 0, right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                binaryPos = mid;
                break;
            }
            if (arr[mid] < target) { // Vì mảng giảm dần, số lớn hơn nằm bên trái
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println("Tìm kiếm nhị phân: Số " + target + (binaryPos != -1 ? " có tại vị trí " + binaryPos : " không tồn tại"));

        scanner.close();
    }
}