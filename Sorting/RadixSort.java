package Sorting;
import java.util.Scanner;
public class RadixSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        System.out.println("print elements before Radix sort:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        for (int pos = 1; max / pos > 0; pos *= 10) {
            radix(arr, pos);
        }
        System.out.println("\nAfter Radix sort the array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
    public static void radix(int[] arr, int pos) {
        int n = arr.length;
        int[] count = new int[10];
        int[] output = new int[n];
        for (int i = 0; i < count.length; i++) {
            count[i] = 0;
        }
        for (int i = 0; i < n; i++) {
            count[(arr[i] / pos) % 10]++;
        }
        for (int i = 1; i <= count.length - 1; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            output[--count[(arr[i] / pos) % 10]] = arr[i];
        }
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
}

