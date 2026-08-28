package Sorting;
import java.util.Scanner;
public class QuickMidSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("print elements before Quick sort:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        quicksort(arr, 0, arr.length - 1);

        System.out.println("\nAfter Quick sort the array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }

    public static void quicksort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int idx = partition(arr, low, high);
        quicksort(arr, low, idx - 1);
        quicksort(arr, idx + 1, high);
    }
    public static int partition(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        int pivot = arr[mid];
        int temp = arr[mid];
        arr[mid] = arr[high];
        arr[high] = temp;

        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

}
//int partition(int arr[], int low, int high) {
//    int pivot = arr[low];  // choose first element as pivot
//    int i = low + 1;
//    for (int j = low + 1; j <= high; j++) {
//        if (arr[j] < pivot) {
//            swap(arr[i], arr[j]);
//            i++;
//        }
//    }
//    swap(arr[low], arr[i - 1]);  // put pivot in correct position
//    return i - 1;  // new pivot position
//}6
