package Sorting;
import java.util.Scanner;
public class CountingSortDescending {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        System.out.println("print elements before Counting sort:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int range=max;
        counting(arr,range);
        System.out.println("\nAfter Counting sort the array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
    public static void counting(int []arr,int range){
        int n=arr.length;
        int []count=new int[range+1];
        int[]output=new int[n];
        for(int i=0;i<range+1;i++){
            count[i]=0;
        }
        for(int i=0;i<n;i++){
            count[arr[i]]++;
        }
      for(int i=range-1;i>=0;i--){
          count[i]+=count[i+1];
      }
        for(int i=n-1;i>=0;i--){
            output[--count[arr[i]]]=arr[i];
        }
        for(int i=0;i<n;i++){
            arr[i]=output[i];
        }
    }
}