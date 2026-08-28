package Queue;
public class LlImplementationOfLinearQueue {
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
        public void add(int x){
            Node temp=new Node(x);
            if(size==0){
                head=tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            return head.val;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else {
                int x = head.val;
                head = head.next;
                size--;
                return x;
            }
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is empty!");
                return;
            }
            else{
                Node temp=head;
                while(temp!=null){
                    System.out.print(temp.val+" ");
                    temp=temp.next;
                }
            }
            System.out.println();
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }

    public static void main(String[] args) {
        Queue q=new Queue();
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.size);
        System.out.println(q.head);
        System.out.println(q.peek());
        System.out.println(q.remove());
        q.add(4);
        q.add(5);
        q.add(3);
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.size);
        System.out.println(q.head);
        System.out.println(q.peek());
        System.out.println(q.remove());
        q.display();
        System.out.println(q.head.val);
        System.out.println(q.tail.val);

    }

}
