package LinkedList;

public class Basic {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(8);
        Node c=new Node(3);
        Node d=new Node(10);
        Node e=new Node(9);
//        System.out.println(a);
//        System.out.println(b.data);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
//        System.out.println(a.next);
//        System.out.println(b);
//        System.out.println(c);
        Node temp=a;
        while(temp!=null){
            System.out.println(temp);
            System.out.println(temp.data+" ");
            temp=temp.next;
        }

    }
}
