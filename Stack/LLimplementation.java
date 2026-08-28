package Stack;

public class LLimplementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class Llstack {
        Node head = null;
        int size = 0;

        void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        int pop() {
            if (head == null) {
                System.out.println("Stack is empty!");
                return -1;
            }
            int x = head.data;
            head = head.next;
            size--;
            return x;
        }

        int peek() {
            if (head == null) {
                System.out.println("Stack is empty.peek not possible");
                return -1;
            }
            return head.data;
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            if (size == 0) return true;
            else return false;
        }

        void displayrev() {
            if(head==null){
                System.out.println("Stack is empty!");
                return ;
            }
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        void display() {
            if(head==null){
                System.out.println("Stack is empty!");
            }
        displayrec(head);
        System.out.println();
    }
    void displayrec(Node h){
          if(h==null){
              System.out.println("empty");
              return;
          }
          displayrec(h.next);
        System.out.print(h.data+" ");
        }
    }

    public static void main(String[] args) {
        Llstack st=new Llstack();
        System.out.println(st.size());
        st.display();
        st.displayrev();
        st.push(5);
        System.out.println(st.size());
        st.pop();
        System.out.println(st.size());
        st.peek();
        System.out.println((st.size()));
        st.push(2);
        st.push(3);
        st.push(4);
        st.display();
        st.displayrev();

    }
}
