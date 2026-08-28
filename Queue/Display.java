package Queue;

import java.util.*;

public class Display {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        Queue<Integer>helper=new LinkedList<>();
       while(q.size()>0){
           System.out.print(q.peek()+" ");//display without using built in function
           helper.add(q.poll());
       }
       while(!helper.isEmpty()){
           q.add(helper.poll());
       }
    }
}
