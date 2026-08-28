package Basics;
import java.util.ArrayList;
import java.util.Random;

//public class ThreadTest {
//    public static void main(String[] args) {
//        MyThread t1 = new MyThread(3);
//        MyThread t2 = new MyThread(4);
//        MyThread t3 = new MyThread(2);
//        try {
//            t1.join();
//            t2.join();
//            t3.join(); // main will wait until all three threads are complete
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        System.out.println(MyThread.list);
//    }
//}
//    class MyThread extends Thread {
//        public static ArrayList<Integer> list = new ArrayList<Integer>();
//        public int num;
//
//        public MyThread(int n) {
//            num = n;
//            start();
//        }
//
//        public void run() {
//            Random rand = new Random();
//            for (int i = 0; i < num; i++)
//                list.add(rand.nextInt(100));
//            System.out.println(Thread.currentThread().getName() + ":" + MyThread.list);
//        }
//    }
public class ThreadTest{
    public static void main(String[] args) {
        MyThread t1 = new MyThread(3);
        MyThread t2 = new MyThread(4);
        MyThread t3 = new MyThread(2);
        System.out.println(MyThread.list);
    }
}
class MyThread extends Thread {
    public static ArrayList<Integer> list = new ArrayList<Integer>();
    public int num;

    public MyThread(int n) {
        num = n;
        start();
    }

    public void run() {
        Random rand = new Random();
        for (int i = 0; i < num; i++)
            list.add(rand.nextInt(100));
        System.out.println(Thread.currentThread().getName() + ":" + MyThread.list);
    }
}