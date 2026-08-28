package DoublyLinkedList;
import java.util.Scanner;
public class BasicImplementation {
    public static class Node{
        int val;Node next;Node prev;
        Node(int val){
            this.val=val;
        }
    }
    public static class Implementation{
        Node head=null;
        Node tail=null;
        public void insertAtHead(int val){
             Node t=new Node(val);
             if(head==null){
                 head=tail=t;
                 return;
             }
             t.next=head;
             head.prev=t;
             head=t;
        }
        public void insertAtTail(int val){
            Node t=new Node(val);
            if(head==null){
                head=tail=t;
                return;
            }
            tail.next=t;
            t.prev=tail;
            tail=t;
        }
        //if tail is not given
//        public void insertAtTail(int val){
//            Node temp=head;
//        Node t=new Node(val);
//            if(head==null){
//                head=tail=t;
//            }
//        while(temp.next!=null){
//            temp=temp.next;
//        }
//        temp.next=t;
//        t.prev=temp;
//        }
        public void insertAtIdx(int idx,int val) {
            if (idx == 0) {
                insertAtHead(val);
                return;
            }
            if (idx == size()) {
                insertAtTail(val);
                return;
            }
            Node t = new Node(val);
            Node temp = head;
            for (int i = 1; i <= idx - 1; i++) {
                temp = temp.next;
            }
            Node r = temp.next;
            temp.next = t;
            t.prev = temp;
            t.next = r;
            r.prev = t;
            //Or
//temp.next.prev=t;
//t.prev=temp;
//t.next=temp.next;
// temp.next = t;
        }
        public void deleteAtHead(){
            if(head==null){
                System.out.println("Empty!");
                return;
            }
            if(head == tail){
                head = tail = null;
                return;
            }
            head = head.next;
            head.prev = null;


        }
        public void deleteAtTail(){
            if(head==null){
                System.out.println("Empty!");
                return;
            }
            if(head == tail){
                head = tail = null;
                return;
            }
            tail = tail.prev;
            tail.next = null;


            //if only head is given then:
//            Node temp=head;
//            while(temp.next!=null){
//               temp=temp.prev;
//               temp.next=null;
//            }
        }
        public void deleteAtIdx(int idx){
            if(head==null){
                System.out.println("Empty!");
                return;
            }
            if(idx==0){
                deleteAtHead();
                return;
            }
            if(idx==size()-1){
                deleteAtTail();
                return;
            }
            Node temp=head;
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
//            Node toDelete = temp.next;
//            temp.next = toDelete.next;
//            if(toDelete.next != null){
//                toDelete.next.prev = temp;


            }
        public int search(int val) {
            Node temp = head;
            int idx = 0;
            while (temp != null) {
                if (temp.val == val) {
                    return idx;
                }
                temp = temp.next;
                idx++;
            }
            return -1; // Not found
        }
        public  void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        public  void displayrev(){
            Node temp=tail;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.prev;
            }
            System.out.println();
        }
        public  void display2(Node random){
            Node temp=random;
            while(temp.prev!=null){
                temp=temp.next;
            }
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        public int size(){
            Node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       Implementation ll = new Implementation();
        int choice, idx, data;
        do {
            System.out.println("All the menu:");
            System.out.println("1. Insert at Head");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Index");
            System.out.println("4. Delete from Head");
            System.out.println("5. Delete from End");
            System.out.println("6. Delete from Index");
            System.out.println("7. Display List in reverse!");
            System.out.println("8.TO search for a specific value");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    ll.insertAtHead(data);
                    ll.display();
                    break;
                case 2:
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    ll.insertAtTail(data);
                    ll.display();
                    break;
                case 3:
                    System.out.println("Enter idx:");
                    idx = sc.nextInt();
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    ll.insertAtIdx(idx,data);
                    ll.display();
                    break;
                case 4:
                    ll.deleteAtHead();
                    ll.display();
                    break;
                case 5:
                    ll.deleteAtTail();
                    ll.display();
                    break;
                case 6:
                    System.out.println("Enter idx:");
                    idx = sc.nextInt();
                    ll.deleteAtIdx(idx);
                    ll.display();
                    break;
                case 7:ll.displayrev();
                      break;
                case 8:int index = ll.search(42);
                    if(index != -1) System.out.println("Found at index: " + index);
                    else System.out.println("Not found!");
                case 0:
                    System.out.println("Exit the system!");
                    break;
                default:
                    System.out.println("Invalid index!");
                    break;
            }
        }
        while (choice != 0);
    }
}
