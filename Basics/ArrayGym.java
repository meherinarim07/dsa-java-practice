package Basics;

public class ArrayGym {
    private int[]data;
    private int size;
    public ArrayGym(int capacity){
        data=new int [capacity];
        size=0;
    }
    public void storeElements(int[] values) {
        for (int val : values) {
            if (size < data.length) {
                data[size] = val;
                size++;
            } else {
                System.out.println("Array is full");
                break;
            }
        }
    }
    public void insert(int value,int position){
        if(position<0||position >size||size>=data.length){
            System.out.println("Invalid Position or array full!");
            return;
        }
        for(int i=size-1;i>=position;i--){
            data[i+1]=data[i];
        }
        data[position]=value;
        size++;
        System.out.println("\u001B[32m✅ Inserted successfully!\u001B[0m");

    }
    public void delete(int position){
        if(position<0||position>=size){
            System.out.println("Invalid position!");
            return;
        }
        for(int i=position;i<size-1;i++){
            data[i]=data[i+1];
        }
        size--;
        System.out.println("Delete Successfully!");
    }
    public void update(int position,int newValue){
        if(position<0||position>=size){
            System.out.println("Invalid position!");
            return;
        }
        data[position]=newValue;
        System.out.println("Updated Successfully!");
    }
    public void splitArray(int divider){
        System.out.println("Split 1(<=" + divider +"):");
        for(int i=0;i<size;i++){
            if(data[i]<=divider) System.out.print(data[i]+" ");
        }
        System.out.println("Split 2(>"+ divider +"):");
        for(int i=0;i<size;i++){
            if(data[i]>divider) System.out.print(data[i]+" ");
        }

    }
    public void LinearSearch(int value){
        for(int i=0;i<size;i++){
            if(data[i]==value){
                System.out.println("\nFound at Index: "+i);
                return;
            }
        }
        System.out.println("\nNot Found!");
    }
    public void BinarySearch(int value){
        int low=0,high=size-1;
        while(low<=high){
            int mid=(low +high)/2;
            if(data[mid]==value){
                System.out.println("Found at Index: "+mid);
                return ;
            }
            else if(data[mid]<value){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println("Not Found!");
    }
    public void reverseArray(){
        System.out.println("Reverse Array:");
        for(int i=size-1;i>=0;i--){
            System.out.print(data[i]+" ");
        }

    }
    public void displayArray(){
        System.out.println("\nCurrent Array:");
        if(size==0){
            System.out.println("Array is empty!");
            return;
        }
        for(int i=0;i<size;i++){
            System.out.print(data[i]+" ");
        }
    }
}
