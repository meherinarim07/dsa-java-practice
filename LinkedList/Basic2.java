package LinkedList;

public class Basic2 {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
    public static void insertAtEnd(Node head,int val){
        Node temp=new Node(val);
        Node t=head;
        while(t.next!=null){
            t=t.next;
        }
        t.next=temp;
    }
    public static void display(Node head){
        while(head!=null){
            System.out.println(head);
            System.out.println(head.data);
            head=head.next;
        }
    }
    public static void displayr(Node head){
        if(head==null)return;
        System.out.println(head);
        System.out.println(head.data);
        displayr(head.next);
    }
    public static void displayrr(Node head){
        if(head==null)return;
        displayrr(head.next);
        System.out.println(head);
        System.out.println(head.data);

    }
    public static int length(Node l){
        int count=0;
        while(l!=null){
            count++;
            l= l.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(8);
        Node c=new Node(9);
        Node d=new Node(10);
        Node e=new Node(7);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        System.out.println("For normal:");
        display(a);
        System.out.println("For recursion:");
        displayr(a);
        System.out.println("For reverse recursion:");
        displayrr(a);
        insertAtEnd(a,4);
        System.out.println("After Inserting:");
        display(a);
        System.out.println("Size:"+length(a));
    }
}
