import java.util.Scanner;

public class BinarySearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = {10, 20, 30, 40, 50, 60, 70};

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int left = 0;
        int right = arr.length - 1;
        int found = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) {
                found = mid;
                break;
            } else if (key < arr[mid]) {
                right = mid - 1;
            } else {
                left= mid + 1;
            }
        }

        if (found == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + found);
        }

        sc.close();
    }
}