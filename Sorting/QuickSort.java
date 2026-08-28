package Sorting;
import java.util.Scanner;
public class QuickSort {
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
        quicksort(arr,0,arr.length-1);

        System.out.println("\nAfter Quick sort the array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
    public static void quicksort(int [] arr,int low,int high){
        if(low>=high){
            return;
        }
        int idx=partiton(arr,low,high);
        quicksort(arr,low,idx-1);
        quicksort(arr,idx+1,high);
    }
    public static int partiton(int []arr,int low,int high){
       int pivot=arr[low];
       int i=low;
       int j=high;
       while(i<j){//For descending
           while(i<=high && arr[i]<=pivot){//here arr[i]>=pivot
               i++;
           }
           while(j>=low && arr[j]>pivot){//here arr[j]<pivot
               j--;
           }
           if(i<j){
               int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
           }
       }
       int temp=arr[j];
       arr[j]=arr[low];
       arr[low]=temp;
       return j;
    }
}