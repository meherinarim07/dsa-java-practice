package Queue.CircularQueue;

public class arrayImplementation {
    public static class Queue{
        int f=-1,r=-1,size=0;
        int []arr=new int[5];
        int n=arr.length;
        public void add(int val){
            if(size==n){
                System.out.println("Queue is full!");
            }
            else if(size==0){
                f=r=0;
                arr[r]=val;
            }
            else if(r<n-1){
                arr[++r]=val;
            }
            else if(r==n-1){
                r=0;
                arr[r]=val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else {
                int val=arr[f];
                if(f==n-1){
                    f=0;
                }
                else f++;
                size --;
                return val;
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
                System.out.println("Queue is empty!");
                return;
            }
            else if(f<=r){
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            else{
                for(int i=f;i<n;i++){
                    System.out.print(arr[i]+" ");
                }
                for(int i=0;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q=new Queue();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.display();
        q.remove();
        q.display();
    }
}
