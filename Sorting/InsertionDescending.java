
package Sorting;
import java.util.Scanner;
public class InsertionDescending {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print elements before Insertion sort:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        //Insertion Sort
        for(int i=1;i<=arr.length-1;i++){
            int j=i;
            while(j>=1 && arr[j]>arr[j-1]){
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
        System.out.println("\n Printing after Insertion Sort:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
