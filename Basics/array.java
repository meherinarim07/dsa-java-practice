package Basics;

import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        int n;
        System.out.println("Enter number:");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int []arr=new int[n+1];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Print array elements:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nPrint Reverse array:");
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        int pos,val;
        System.out.println("\nIn which position want to insert:");
        pos=sc.nextInt();
        System.out.println("Insert value:");
        val=sc.nextInt();
        for(int i=n-1;i>=pos;i--){
            arr[i+1]=arr[i];
        }
        arr[pos]=val;
        System.out.println("After inserting the array:");
        for(int i=0;i<=n;i++){
            System.out.print(arr[i]+" ");
        }
        int del;
        System.out.println("Delete position:");
        del=sc.nextInt();
        for(int i=del;i<=n-1;i++){
            arr[i]=arr[i+1];
        }
        System.out.println("After deleting the Array:");
        for(int i=0;i<=n-1;i++){
            System.out.print(arr[i]+" ");
        }
        int idx1;
        System.out.println("Updating Index:");
        idx1=sc.nextInt();
        int upval;
        System.out.println("Enter update value:");
        upval=sc.nextInt();
        arr[idx1]=upval;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int mid=n/2+n%2;
        int []a=new int[mid];
        int []b=new int[n-mid];
        System.out.println("First split Array:");
        for(int i=0;i<mid;i++){
            a[i]=arr[i];
            System.out.print(a[i]+" ");
        }
        System.out.println("Second split array:");
        int j=0;
        for(int i=mid;i<n;i++) {
            b[j]=arr[i];
            System.out.print(b[j]+" ");
            j++;
        }
        int x;
        System.out.println("Enter search elemnt for linear search:");
        x=sc.nextInt();
        int idx2=-1;
        for(int i=0;i<mid;i++){
            if(a[i]==x){
                idx2=i;
                break;
            }
        }
        if(idx2==-1){
            System.out.println("Number not Found");
        }
        else{
            System.out.println("Number found at "+idx2+"& Linear search complete");
        }
        int idx3=-1;
        int m;
        int low=0,high=(n-mid)-1;
        int y;
        System.out.println("ENter search element for binary search:");
        y=sc.nextInt();
        while(low<=high) {
            m = (low + high) / 2;
            if (b[m] == y) {
                idx3 = m;
                break;
            } else if (b[m] < y) {
                low = m + 1;
            } else {
                high = m - 1;
            }
        }
          if(idx3==-1){
              System.out.println("Y not found");
          }
          else{
              System.out.println("Number found at "+idx3+"& Binary search completed.");
          }
     }

    }

