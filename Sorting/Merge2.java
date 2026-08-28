package Sorting;

import java.util.Scanner;

public class Merge2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int []arr=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
        }
        System.out.println("Before sorting:");
        for(int ele:arr) System.out.print(ele+" ");
        mergeSort(arr,0,n-1);
        System.out.println("After  sorting:");
        for(int ele:arr) System.out.print(ele+" ");
    }

    private static void mergeSort(int[] arr, int l, int r) {
        int n=arr.length;
        if(n==1) return;
        int a[]=new int[n/2];
        int b[]=new int[n-n/2];
        int idx=0;
        for(int i=0;i<a.length;i++)a[i]=arr[idx++];
        for(int i=0;i<b.length;i++)b[i]=arr[idx++];
        mergeSort(a,0,a.length-1);
        mergeSort(b,0,b.length-1);
        merge(a,b,arr);

    }
    public  static void merge(int []a,int[]b,int []c){
        int i=0,j=0,k=0;
        while(i<a.length&&j<b.length){
            if(a[i]<=b[j])c[k++]=a[i++];
            else c[k++]=b[j++];
        }
        while(i<a.length)c[k++]=a[i++];
        while(j<b.length)c[k++]=b[j++];
    }
}
