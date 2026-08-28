package Queue.CircularQueue;
import java.util.*;
public class CQiimplementationUsingArray {
    public static class Queue{
        int front=-1,rear=-1,size=0,n;
        int []qrr;
        public Queue(int n) {
            this.n=n;
            qrr = new int[n];
        }
        public void enque(int val){
            if(size==n){
                System.out.println("Overflow!!");
                return;
            }
           else if(size==0){
               front=rear=0;
               qrr[rear]=val;
            }
           else if(rear<n-1){
               qrr[++rear]=val;
            }
           else if(rear==n-1){
               rear=0;
               qrr[rear]=val;
            }
           size++;
        }
        public int deque(){
            if(size==0){
                System.out.println("Underflow!");
                return -1;
            }
            else{
                int val=qrr[front];
                if(front==n-1) front=0;
                else  front++;
                size--;
                return val;
            }
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else return qrr[front];
        }
        public boolean isEmpty(){
            if(size==0)return true;
            else return false;
        }
        public void display(){
            System.out.println("Display all element in queue:");
            if(size==0){
                System.out.println("Queue is empty!");
                return;
            }
            else if(front<=rear){
               for(int i=front;i<=rear;i++){
                   System.out.print(qrr[i]+" ");
               }
            }
            else {
                for(int i=front;i<n;i++){
                    System.out.print(qrr[i]+" ");
                }
                for(int i=0;i<=rear;i++){
                    System.out.print(qrr[i]+" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int size = sc.nextInt();
        Queue q = new Queue(size);
         int choice;
         do{
             System.out.println("Choose an operation:");
             System.out.println("1.Enqueue");
             System.out.println("2.Deque");
             System.out.println("3.Search peek value");
             System.out.println("4.Check if the queue is empty");
             System.out.println("0 to exit");
             System.out.println("Enter your choice:");
             choice=sc.nextInt();
             switch(choice){
                 case 1:
                     System.out.println("Enter value:");
                     int item=sc.nextInt();
                     q.enque(item);
                     q.display();
                     break;
                 case 2:
                     System.out.println("Delete element:"+q.deque());
                      q.display();
                      break;
                 case 3:
                     System.out.println("Peek value:"+q.peek());
                     break;
                 case 4:
                     System.out.println("Queue is empty?:"+q.isEmpty());
                     break;
                 case 0:
                     System.out.println("Exit!");
                     break;
                 default:
                     System.out.println("Invalid choice!");
                     break;
             }
         }
         while(choice!=0);
    }
}
