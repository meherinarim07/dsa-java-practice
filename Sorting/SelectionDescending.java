package Sorting;
import java.util.Scanner;
public class SelectionDescending {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int []arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Printing elements before Selelction sort:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        //Selection Sort
        for(int i=0;i<arr.length-1;i++){
            int max=Integer.MIN_VALUE;
            int maxidx=-1;
            for(int j=i;j<=arr.length-1;j++){
                if(max<arr[j]){
                    max=arr[j];
                    maxidx=j;
                }
            }
            int temp=arr[maxidx];
            arr[maxidx]=arr[i];
            arr[i]=temp;
        }
        System.out.println("\nPrinting elements after Selelction sort:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
