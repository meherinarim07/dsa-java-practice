package Basics;

import javax.swing.text.FlowView;
import java.util.Scanner;

public class interpolmethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter size:");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            System.out.print(arr[i] + " ");
        }
        int key;
        System.out.println("\nEnter searching elements:");
        key = sc.nextInt();
        int index = interpolationSearch(arr, key);
        if(index!=-1){
            System.out.println("Found at index:"+index);
        }
        else{
            System.out.println("Not Found!");
        }
    }


    private static int interpolationSearch(int[] arr, int key) {
        int h=arr.length-1,l=0,mid;
        while(l<=h){
            mid=l+(h-l)*(key-arr[l])/(arr[h]-arr[l]);
            System.out.println("MIddle is:"+mid);
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<key){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return -1;
    }
}