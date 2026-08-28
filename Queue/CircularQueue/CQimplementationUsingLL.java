package Queue.CircularQueue;

public class CQimplementationUsingLL {
    public static class Node{
        int val;
        Node next;
        public Node(int val){
            this.val=val;
        }
    }
    public static class Queue{
        Node head=null;
        Node tail=null;
        int size=0;
        public void add(int val){
            Node temp=new Node(val);
            if(size==0){
                head=tail=temp;
                tail.next=head;
            }
            else{
                tail.next=temp;
                tail=temp;
                tail.next=head;
            }
            size++;
        }
        public int remove() {
            if (size == 0) {
                System.out.println("Queue is empty!");
                return -1;
            } else {
                int val = head.val;
                if(size==1){
                    head=tail=null;
                }
                else {
                    head = head.next;
                    tail.next = head;
                }
                size--;
                return val;
            }
        }
        public int peek(){
            if (size == 0) {
                System.out.println("Queue is empty!");
                return -1;
            }
            else{
                return head.val;
            }
        }
        public void display(){
            if (size == 0) {
                System.out.println("Queue is empty!");
                return ;
            }
            else{
                Node temp=head;
               do{
                    System.out.print(temp.val+" ");
                    temp=temp.next;
                }
               while(temp!=head);
            }
            System.out.println();
        }
        public boolean isEmpty(){
            if(size==0)return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.display();
        System.out.println("Removed: " + q.remove());
        q.display();
        System.out.println("Peek: " + q.peek());
        System.out.println(q.isEmpty());
    }


}
