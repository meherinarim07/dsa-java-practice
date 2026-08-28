package LinkedList;
import java.util.Scanner;
public class MainImplementation {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
    public static class LL {
        Node head = null;
        Node tail = null;
        int[] arr = new int[size()];

        public void insertAtHead(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        public void insertAtTail(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
        }

        void insertAtIdx(int idx, int val) {
            if (idx == 0) {
                insertAtHead(val);
                return;
            } else if (idx == size()) {
                insertAtTail(val);
                return;
            } else {
                Node t = new Node(val);
                Node temp = head;
                for (int i = 1; i < idx; i++) {
                    temp = temp.next;
                }
                t.next = temp.next;
                temp.next = t;
            }
        }

        void deleteAtHead() {
            if (head == null) {
                System.out.println("Empty Linked List!");
                return;
            }
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
        }

        void deleteAtTail() {
            if (head == null) {
                System.out.println("Empty Linked List!");
                return;
            }
            if (head == tail) {
                head = tail = null;
                return;
            }
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;
        }

        void deleteAtIdx(int idx) {
            Node temp = head;
            if (idx == 0) {
                deleteAtHead();
            }
            if (idx == size() - 1) {
                deleteAtTail();
            }
            for (int i = 1; i < idx; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }

        void insertAtMid(int val) {
            Node t = new Node(val);
            if (head == null) {
                head = tail = t;
                return;
            }
            if (head.next == null) {
                head.next = t;
                tail = t;
                return;
            }
            Node slow = head;
            Node fast = head;
            while (fast.next.next != null && fast.next.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            t.next = slow.next;
            slow.next = t;
        }

        void deleteAtMid() {
            if (head == null) {
                System.out.println("Empty!");
            }
            if (head.next == null) {
                head = tail = head.next;
                return;
            }
            Node slow = head;
            Node fast = head;
            while (fast.next.next != null && fast.next.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            slow.next = slow.next.next;
        }

        int size() {
            int count = 0;
            Node temp = head;
            while (temp != null) {
                count++;
                temp = temp.next;
            }
            return count;
        }

        void display() {
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        void display2() {
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            Node temp = head;
            displayRev(temp);
            System.out.println();
        }

        void displayRev(Node h) {
            if (h == null) {
                return;
            }
            displayRev(h.next);
            System.out.print(h.data + " ");
        }

        void searchByVal(int data) {
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            int idx = 0;
            Node temp = head;
            while (temp != null) {
                if (temp.data == data) {
                    System.out.println("Value found at Idx:" + idx);
                    return;
                }
                temp = temp.next;
                idx++;
            }
        }

        void searchByPosition(int pos) {
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            Node temp = head;
            for (int i = 1; i < pos; i++) {
                temp = temp.next;
            }
            System.out.println("Data of specific index:" + temp.data);
        }

        void convertIntoAnArray() {
            Node temp = head;
            System.out.println("Print array:");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = temp.data;
                System.out.print(arr[i] + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        void convertIntoCircular() {
            tail.next = head;
            Node temp = head;
            System.out.println("Print Circular List: ");
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            } while (temp != head);
        }
        void swap(){
            if(size()%2!=0){
                System.out.println("Odd number!no swapping");
                return;
            }
            Node prev=head;
            Node temp=head;
            Node a=null;
            Node b=null;
            while(temp!=null&&prev.next!=null&&prev.next.next!=null){
                temp=temp.next;
                a=temp;
                b=prev;
                prev=prev.next.next;
                temp=prev.next;
            }
            temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
    }
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        LL ll=new LL();
        int val,idx,choice;
        do{
            System.out.println("All the menu:");
            System.out.println("1. Insert at Head");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Index");
            System.out.println("4. Delete from Head");
            System.out.println("5. Delete from End");
            System.out.println("6. Delete from Index");
            System.out.println("7.Print in reverse:");
            System.out.println("8.Delete at mid");
            System.out.println("9.Total Node:");
            System.out.println("10.Insert at mid");
            System.out.println("11.Search by value:");
            System.out.println("12.Search by position:");
            System.out.println("13.Convert into array:");
            System.out.println("14.Convert into circular:");
            System.out.println("15.Swap Consecutively");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter value:");
                    val=sc.nextInt();
                    ll.insertAtHead(val);
                    ll.display();
                    break;
                case 2: System.out.println("Enter value:");
                    val=sc.nextInt();
                    ll.insertAtTail(val);
                    ll.display();
                    break;
                case 3: System.out.println("Enter value:");
                    val=sc.nextInt();
                    System.out.println("ENter idx:");
                    idx=sc.nextInt();
                    ll.insertAtIdx(idx,val);
                    ll.display();
                    break;
                case 4:ll.deleteAtHead();
                    ll.display();
                    break;
                case 5:ll.deleteAtTail();
                    ll.display();
                    break;
                case 6:
                    System.out.println("Enter idx:");
                    idx=sc.nextInt();
                    ll.deleteAtIdx(idx);
                    ll.display();
                    break;
                case 7:
                    ll.display2();
                    break;
                case 8:ll.deleteAtMid();
                    ll.display();
                    break;
                case 9:
                    System.out.println("TOTAL NODE:"+ll.size());
                    break;
                case 10: System.out.println("Enter value:");
                    int d=sc.nextInt();
                    ll.insertAtMid(d);
                    ll.display();
                    break;
                case 11:
                    System.out.println("Enter value:");
                    int v=sc.nextInt();
                    ll.searchByVal(v);
                    break;
                case 12:
                    System.out.println("Enter position:");
                    int pos=sc.nextInt();
                    ll.searchByPosition(pos);
                    break;
                case 13:ll.convertIntoAnArray();
                    break;
                case 14:ll.convertIntoCircular();
                    break;
                case 15:ll.swap();
                    break;
                case 0:
                    System.out.println("Exit!");
                    break;
                default:
                    System.out.println("Choose correct option!");
                    break;
            }
        }while(choice!=0);
    }

}