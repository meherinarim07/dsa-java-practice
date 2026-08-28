package CircularLinkedList;

public class SinglyCircularImplementation {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class SCL{
        Node head=null;
        Node tail=null;
        void insertAtHead(int val){
            Node t=new Node(val);
            if(head==null){
                head=tail=t;
                tail.next=head;
            }
            t.next=head;
            head=t;
            tail.next=head;
        }
        void insertAtTail(int val){
            Node t=new Node(val);
            if(head==null){
                head=tail=t;
                tail.next=head;
            }
            tail.next=t;
            tail=t;
            tail.next=head;
        }
        void insertAtIdx(int idx,int val){
            if(idx<0||idx>size()){
                System.out.println("Invalid!");
                return;
            }
            Node t=new Node(val);
            if(idx==0){
                insertAtHead(val);
                return;
            }
            if(idx==size()){
                insertAtTail(val);
                return;
            }
            Node temp=head;
            for(int i=1;i<idx;i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }
        void deleteAtHead(){
            if(head==null){
                System.out.println("Empty!");
                return;
            }
            if(head==tail){
                head=tail=null;
                return;
            }
            head=head.next;
            tail.next=head;
        }
        void deleteAtTail(){
            if(head==null){
                System.out.println("Empty!");
                return;
            }
            if(head==tail){
                head=tail=null;
                return;
            }
            Node temp=head;
            while(temp.next!=tail){
                temp=temp.next;
            }
            temp.next=null;
            tail=temp;
        }
        void deleteAtIdx(int idx){
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            if (idx < 0 || idx >= size()) {
                System.out.println("Invalid index!");
                return;
            }
            if (idx == 0) {
                deleteAtHead();
                return;
            }
           Node temp=head;
            for(int i=1;i<idx;i++){
                temp=temp.next;
            }
            Node t=temp.next;
            temp.next=t.next;
            if(t==tail){
                tail=temp;
            }
        }
        int search(int val){
            if(head==null)return -2;
            int idx=0;
            Node temp=head;
            do{
                if(temp.val==val)return idx;
                temp=temp.next;
                idx++;
            }while(temp!=head);
            return -1;
        }
        void display(){
            if (head == null) {
                System.out.println("Empty!");
                return;
            }
            Node temp=head;
            do{
                System.out.print(temp.val+" ");
                temp=temp.next;
            }while(temp!=head);
            System.out.println();
        }
        int size(){
            int count=0;
            Node temp=head.next;
            while(temp!=head) {
                count++;
                temp=temp.next;
            }
            return count;
        }
    }
    public static void main(String[] args) {
     SCL cl = new SCL();
        cl.insertAtHead(10);
        cl.insertAtTail(20);
        cl.insertAtTail(30);
        cl.display(); // Output: 10 20 30
        cl.deleteAtHead();
        cl.display(); // Output: 20 30
        cl.deleteAtTail();
        cl.display(); // Output: 20
        System.out.println("Size: " + cl.size()); // Output: 1
        System.out.println("Search 20: " + cl.search(20)); // Output: 0
    }
}
