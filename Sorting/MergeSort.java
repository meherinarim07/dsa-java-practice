package Sorting;
import java.util.Scanner;
public class MergeSort {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print elements before Merge sort:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        divide(arr,0,arr.length-1);
        System.out.println("\nAfter merge sort the array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    public static void conquer(int[] arr, int start, int mid, int end) {
        int[]merge=new int[end-start+1];
        int idx1=start;
        int idx2=mid+1;
        int x=0;
        while(idx1<=mid && idx2<=end){
            if(arr[idx1]<arr[idx2]){
                merge[x]=arr[idx1];
                x++;
                idx1++;
            }
            else{
                merge[x]=arr[idx2];
                x++;
                idx2++;//*
            }

        }
        while(idx1<=mid){
            merge[x++]=arr[idx1++];
        }
        while(idx2<=end){
            merge[x++]=arr[idx2++];
        }
        for(int i=0,j=start;i<merge.length;i++,j++){
            arr[j]=merge[i];
        }
    }
    public static void divide(int []arr,int start,int end){
        int mid=start+(end-start)/2;
        if(start>=end){
            return;
        }
        divide(arr,start,mid);
        divide(arr,mid+1,end);
        conquer(arr,start,mid,end);

    }

}
