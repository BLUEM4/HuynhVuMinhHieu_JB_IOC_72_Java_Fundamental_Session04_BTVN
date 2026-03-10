import java.util.Scanner;
import java.util.Arrays;
// [ Xuất sắc ] Quản lý điểm số sinh viên
public class BT05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();
        double[] scores = new double[n];
        boolean isSortedAsc = false;
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
            scores[i] = scanner.nextDouble();
        }

        int choice;
        do {
            // --- MENU CHÍNH ---
            System.out.println("\n--- QUẢN LÝ ĐIỂM SINH VIÊN ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Danh sách điểm:");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên " + (i + 1) + ": " + scores[i]);
                    }
                    break;

                case 2:
                    System.out.println("Chọn cách sắp xếp:\n1. Tăng dần\n2. Giảm dần");
                    int sortType = scanner.nextInt();
                    bubbleSort(scores, sortType == 1);
                    isSortedAsc = (sortType == 1);
                    System.out.println("Đã sắp xếp " + (isSortedAsc ? "tăng dần." : "giảm dần."));
                    break;

                case 3:
                    System.out.print("Nhập điểm cần tìm: ");
                    double target = scanner.nextDouble();


                    int linearPos = linearSearch(scores, target);
                    System.out.println("Tìm kiếm tuyến tính: " + (linearPos != -1 ? "Tìm thấy tại vị trí " + (linearPos + 1) : "Không tìm thấy"));


                    if (isSortedAsc) {
                        int binaryPos = binarySearch(scores, target);
                        System.out.println("Tìm kiếm nhị phân (mảng tăng dần): " + (binaryPos != -1 ? "Tìm thấy tại vị trí " + (binaryPos + 1) : "Không tìm thấy"));
                    } else {
                        System.out.println("Lưu ý: Tìm kiếm nhị phân chỉ khả dụng khi mảng đã sắp xếp tăng dần.");
                    }
                    break;

                case 4:
                    double sum = 0, max = scores[0], min = scores[0];
                    for (double s : scores) {
                        sum += s;
                        if (s > max) max = s;
                        if (s < min) min = s;
                    }
                    double avg = sum / n;
                    int aboveAvgCount = 0;
                    for (double s : scores) if (s > avg) aboveAvgCount++;

                    System.out.printf("Điểm trung bình: %.1f\n", avg);
                    System.out.println("Điểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " + min);
                    System.out.println("Số sinh viên có điểm trên trung bình: " + aboveAvgCount);
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
        scanner.close();
    }




    public static void bubbleSort(double[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                boolean condition = ascending ? (arr[j] > arr[j + 1]) : (arr[j] < arr[j + 1]);
                if (condition) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    public static int linearSearch(double[] arr, double target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }


    public static int binarySearch(double[] arr, double target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}