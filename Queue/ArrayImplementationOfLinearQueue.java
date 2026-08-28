package Queue;

public class ArrayImplementationOfLinearQueue {
    public static class Queue{
        int f=-1,r=-1,size=0;
        int[]arr=new int [5];
        int n=arr.length;
        public void add(int val){
            if(r==n-1){
                System.out.println("Queue is full!");
                return;
            }
            else if(f==-1){
                f=r=0;
                arr[r]=val;
            }
            else{
                arr[++r]=val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else {
                f++;
                size--;

                return arr[f - 1];
            }
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            return arr[f];
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is Empty!");
                return;
            }
            else{
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q=new Queue();
        q.display();
        System.out.println(q.isEmpty());
        q.add(2);
        q.add(3);
//        q.add(4);
//        q.add(5);
        System.out.println(q.isEmpty());
        q.display();
        System.out.println(q.peek());
        q.remove();
        q.remove();
        q.display();
        System.out.println(q.size);
        q.remove();
    }
}
