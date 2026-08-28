package CircularLinkedList;

public class DoublyCircularList {
    public static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }
        public static class DCL{
            Node head=null;
            Node tail=null;
            void insertAtHead(int val){
                Node t=new Node(val);
                if(head==null){
                    head=tail=t;
                    head.next=head.prev=head;
                    return;
                }
                t.next=head;
                t.prev=tail;
                head.prev=t;
                tail.next=t;
                head=t;
            }
            void insertAtTail(int val){
                Node t=new Node(val);
                if(head==null){
                    head=tail=t;
                    head.next=head.prev=head;
                    return;
                }
                t.prev=tail;
                t.next=head;
                tail.next=t;
                head.prev=t;
                tail=t;
            }
            void insertAtIdx(int idx,int val){
                if(idx<0||idx>size()){
                    System.out.println("Wrong iIndex!");
                    return;
                }
                if(idx==0){
                    insertAtHead(val);
                    return;
                }
                if(idx==size()){
                    insertAtTail(val);
                    return;
                }
                Node t=new Node(val);
                Node temp=head;
                for(int i=1;i<idx;i++){
                    temp=temp.next;
                }
                Node r=temp.next;
                temp.next=t;
                t.prev=temp;
                t.next=r;
                r.prev=t;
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
                head.prev=tail;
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
                tail=tail.prev;
                tail.next=head;
                head.prev=tail;
            }
            void deleteAtIdx(int idx){
                if(head==null){
                    System.out.println("Empty!");
                    return;
                }
                if(idx<0||idx>size()){
                    System.out.println("Wrong iIndex!");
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
                for(int i=1;i<idx;i++){
                    temp=temp.next;
                }
                Node t=temp.next;
                temp.next=t.next;
                t.next.prev=temp;
            }
            void display(){
                if(head==null){
                    System.out.println("empty");
                    return;
                }
                Node temp=head;
                do{
                    System.out.print(temp.data+" ");
                    temp=temp.next;
            }while(temp!=head);
                System.out.println();
        }
        void displayrev(){
            if(head==null){
                System.out.println("empty");
                return;
            }
            Node temp=tail;
            do{
                System.out.print(temp.data+" ");
                temp=temp.prev;
            }while(temp!=tail);
            System.out.println();
            }
            int size(){
                if(head==null){
                    return 0;
                }
                int count=0;
                Node temp=head;
                do{
                    count++;
                    temp=temp.next;
                }while(temp!=head);
                return count;
            }
            int search(int val){
                if(head==null)return -1;
                int idx=0;
                Node temp=head;
                do{
                    if(temp.data==val)return idx;
                    temp=temp.next;
                    idx++;
                }while(temp!=head);
                return -1;
            }
        }
        public static void main(String[] args) {
      DCL cl = new DCL();
            cl.insertAtHead(10);
            cl.insertAtTail(20);
            cl.insertAtTail(30);
            cl.display();   // Output: 10 20 30
            cl.displayrev();  // Output: 30 20 10
            cl.deleteAtHead();
            cl.display();   // Output: 20 30
            cl.deleteAtTail();
            cl.display();   // Output: 20
            System.out.println("Size: " + cl.size());         // Output: 1
            System.out.println("Search 20: " + cl.search(20)); // Output: 0
        }

    }

