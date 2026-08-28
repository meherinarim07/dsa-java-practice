package LinkedList;
import java.util.Scanner;
public class LinkedList {
    public static class Node {
        int val;
        Node next;
        public Node(int val) {
            this.val = val;
        }
    }
    public static class List {
        Node head = null;
        void insertAtEND(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                return;
            }
            Node t = head;
            while (t.next != null) {
                t = t.next;
            }
            t.next=temp;
        }

        void insertAtFirst(int val) {
            Node temp = new Node(val);
            if(head==null){
                head=temp;
                return;
            }
            temp.next=head;
            head=temp;
        }

        void insertAtIdx(int idx, int val) {
            if (idx == 0) {
                insertAtFirst(val);
                return;
            }
            Node temp = new Node(val);
            Node t = head;
            for (int i = 0; i < idx - 1 && t != null; i++) {
                t = t.next;
            }
            if (t == null) {
                System.out.println("Invalid Index!");
                return;
            }

            temp.next = t.next;
            t.next = temp;
        }

        void deleteFromHead() {
            if (head == null) {
                System.out.println("List is empty!");
                return;
            }
            head = head.next;
        }

        void deleteAtEnd() {
            if (head == null) {
                System.out.println("List empty!");
                return;
            }
            if(head.next==null){
                head=null;
                return;
            }
            Node temp = head;
            while (temp.next != null && temp.next.next!=null) {
                temp = temp.next;
            }
            temp.next = null;
        }

        void deletAtIndex(int idx) {
            if (head == null) {
                System.out.println("list empty!");
                return;
            }
            if (idx == 0) {
                deleteFromHead();
                return;
            }
            Node temp = head;
            for (int i = 0; i < idx - 1 && temp.next != null; i++) {
                temp = temp.next;
            }
            if (temp.next == null) {
                System.out.println("Invalid index!");
                return;
            }
            temp.next = temp.next.next;
        }

        void display() {
            if (head == null) {
                System.out.println("Nothing to show!");
                return;
            }
            Node temp = head;
            System.out.println("Display Linked List:");
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List ll = new List();
        int choice, idx, data;
        do {
            System.out.println("All the menu:");
            System.out.println("1. Insert at Head");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Index");
            System.out.println("4. Delete from Head");
            System.out.println("5. Delete from End");
            System.out.println("6. Delete from Index");
            System.out.println("7. Display List");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    ll.insertAtFirst(data);
                    ll.display();
                    break;
                case 2:
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    ll.insertAtEND(data);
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
                    ll.deleteFromHead();
                    ll.display();
                    break;
                case 5:
                    ll.deleteAtEnd();
                    ll.display();
                    break;
                case 6:
                    System.out.println("Enter idx:");
                    idx = sc.nextInt();
                    ll.deletAtIndex(idx);
                    ll.display();
                    break;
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