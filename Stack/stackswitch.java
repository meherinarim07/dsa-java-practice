package Stack;

import java.util.Scanner;
public class stackswitch {
    static int[]stack;
    static int top=-1;
    static int size;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        size=sc.nextInt();
        stack=new int[size];
        int choice;
        do{
            System.out.println("1.push\n");
            System.out.println("2.pop\n");
            System.out.println("3.Chek if stack empty or not\n");
            System.out.println("4.check if stack is full\n");
            System.out.println("5.get size\n");
            System.out.println("6.get top value\n");
            System.out.println("7.get peek value\n");


            System.out.println("0. Exit\n");
            System.out.println("Enter choice:");
            choice=sc.nextInt();
            switch(choice){
                case 1:if(top==size-1){
                    System.out.println("Stack overflow");
                }
                else{
                    System.out.println("Enter value:");
                    int value=sc.nextInt();
                    top++;
                    stack[top]=value;
                }
                    printstack();
                    break;
                case 2:if(top==-1){
                    System.out.println("Underflow!");
                }
                else{
                    stack[top]=0;
                    top--;
                }
                    printstack();
                    break;
                case 3:System.out.println(isEmpty());
                    break;
                case 4:System.out.println(isFull());
                    break;
                case 5:System.out.println("Size is:"+size());
                    break;
                case 6:System.out.println("Top index:"+getTop());
                    break;
                case 7:System.out.println("Peek value:"+isPeek());
                    break;

                case 0:System.out.println("Exit");
                    break;
                default:System.out.println("Invalid!");
                    break;
            }
        }
        while(choice!=0);

    }
    static void printstack(){
        System.out.println("Print full stack:");
        if(top==-1){
            System.out.println("No elements to show!");
            return;
        }
        for(int i=0;i<=top;i++){
            System.out.print(stack[i]+" ");
        }
    }
    static boolean isEmpty(){
        if(top==-1){
            return true;
        }
        else{
            return false;
        }
    }
    static boolean isFull(){
        if(top==size-1){
            return true;
        }
        return false;
    }
    static int size(){
        return top+1;
    }
    static int getTop(){
        return top;
    }
    static int isPeek(){
        if(top==-1){
            System.out.println("No element is there!");
            return -1;
        }
        return stack[top];
    }
}