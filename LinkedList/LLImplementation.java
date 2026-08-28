package LinkedList;

import java.util.Scanner;

public class LLImplementation {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
    public static class LL{
        Node head=null;
        Node tail=null;
        void insertAtHead(int val){
            Node temp=new Node(val);
            if(head==null){
                head=tail=temp;
            }else{
                temp.next=head;
                head=temp;
            }
        }
        void insertAtLast(int val){
            Node temp=new Node(val);
            if(head==null){
                head=tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
        }
        void insertAtIdx(int idx,int val){
            if(idx==0){
                insertAtHead(val);
                return;
            }
            else if(idx==size()){
                insertAtLast(val);
                return;
            }else{
                Node t=new Node(val);
                Node temp=head;
                for(int i=0;i<idx-1;i++){
                    temp=temp.next;
                }
                t.next=temp.next;
                temp.next=t;
            }
        }
        void deleteAtHead(){
            if(head==null){
                System.out.println("Empty Linked List!");
                return;
            }if (head == tail) {
                head = tail = null;
            }else {
                head = head.next;
            }
        }
        void deleteAtLast(){
            if(head==null){
                System.out.println("Empty Linked List!");
                return;
            }if(head == tail){
                head = tail = null;
                return;
            }
            Node temp=head;
            while(temp.next.next!=null){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            tail=temp;
        }
        void deleteAtIdx(int idx){
            Node temp=head;
            if(head==null){
                System.out.println("Empty ll!");
                return;
            }
            if(idx==0) {
                if (head == tail) {
                    head = tail = null;
                }
                else {
                    head = head.next;
                }
                return;
            }
            else{
                for(int i=0;i<idx-1;i++){
                    temp=temp.next;
                }
                if (temp.next == tail) {
                    tail = temp;
                }
                temp.next=temp.next.next;
            }
        }
        //For even delete at right mid
        void deleteAtMid(){
            if(head.next==null) {
                head=head.next;
                return;
            }
            Node fast=head;
            Node slow=head;
            while(fast.next.next!=null&&fast.next.next.next!=null){
                slow=slow.next;
                fast=fast.next.next;
            }
            slow.next=slow.next.next;
        }
        void deleteAfterMid(){
            if(head.next==null) {
                head=head.next;
                return;
            }
            Node fast=head;
            Node slow=head;
            while(fast.next!=null&&fast.next.next!=null){
                slow=slow.next;
                fast=fast.next.next;
            }
            slow.next=slow.next.next;
        }
        void insertAtMid(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                return;
            }
            if(head.next==null) {
               head.next=temp;
                return;
            }
            Node fast=head;
            Node slow=head;
            while(fast.next.next!=null&&fast.next.next.next!=null){
                slow=slow.next;
                fast=fast.next.next;
            }
           temp.next=slow.next;
            slow.next=temp;
        }
       void insertAfterMid(int newValue) {
            if (head == null) {
                System.out.println("The list is empty. Cannot insert at mid.");
                return;
            }
            if (head.next == null) {
                head.next = new Node(newValue);
                return;
            }
            Node slow = head;
            Node fast = head;
            while (fast!=null&&fast.next != null ) {
                slow = slow.next;
                fast = fast.next.next;
            }
            Node temp = new Node(newValue);
          temp.next = slow.next;
            slow.next = temp;
            return;
        }
        int size(){
            Node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }
        void display(){
            if(head==null){
                System.out.println("Empty !");
                return;
            }else{
                Node temp=head;
                while(temp!=null){
                    System.out.print(temp.data+" ");
                    temp=temp.next;
                }
                System.out.println();
            }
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
            System.out.println("7.Delete after the mid ");
            System.out.println("8.Delete at mid");
            System.out.println("(9.Insert after mid");
            System.out.println("10.Insert at mid");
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
                    ll.insertAtLast(val);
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
                case 5:ll.deleteAtLast();
                    ll.display();
                    break;
                case 6:
                    System.out.println("Enter idx:");
                    idx=sc.nextInt();
                    ll.deleteAtIdx(idx);
                    ll.display();
                    break;
                case 7:ll.deleteAfterMid();
                    ll.display();
                    break;
                case 8:ll.deleteAtMid();
                ll.display();
                break;
                case 9:
                    System.out.println("Enter value:");
                    int data=sc.nextInt();
                    ll.insertAfterMid(data);
                    ll.display();
                    break;
                case 10: System.out.println("Enter value:");
                    int d=sc.nextInt();
                    ll.insertAtMid(d);
                    ll.display();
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
