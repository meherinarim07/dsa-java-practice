package Queue;

import java.util.ArrayDeque;
//import java.util.LinkedList;
import java.util.Queue;

public class Basic {
    public static void main(String[] args) {
        //Queue<Integer> qt=new LinkedList<>();
        Queue<Integer>q=new ArrayDeque<>();
        q.add(5);
        q.add(4);
        q.add(3);
        q.add(2);
        System.out.println(q);
        q.remove();
        q.remove();
        System.out.println(q);
        System.out.println(q.element());
        System.out.println(q.peek());
        System.out.println(q.poll());
        System.out.println(q);
        System.out.println(q.isEmpty());
        System.out.println(q.size());
        System.out.println(q.offer(56));
        System.out.println(q);
    }
}
