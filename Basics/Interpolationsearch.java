package Basics;

import java.util.Scanner;

public class Interpolationsearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter size:");
        n=sc.nextInt();
        int []arr=new int [n];
        System.out.println("Enter array elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i]+" ");
        }
        int key;
        System.out.println("\nEnter searching elements:");
        key=sc.nextInt();
        int low=0;
        int high=arr.length-1;
        int idx=-1,mid;
        while(low<=high && key>=arr[low] && key<=arr[high]){
            mid=low+(high-low)*(key-arr[low])/(arr[high]-arr[low]);
            System.out.println("Position is:"+mid);
            if(arr[mid]==key){
                idx=mid;
                System.out.println("Found at idx:"+mid);
                break;
            }
            else if(arr[mid]>key){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        if(idx==-1){
            System.out.println("Not Found!");
        }
    }
}
