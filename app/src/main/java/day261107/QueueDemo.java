package day261107;

/**
 * https://liaoxuefeng.com/books/java/collection/deque/index.html
 */

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {

        // <> Java 中叫范型 Generic; C++ Template
        // Queue: FIFO，先进先出
        Queue<String> queue = new LinkedList<>();

        // 向队尾添加元素
        queue.offer("a");
        queue.offer("b");

        // 从队首取得元素并且删除
//        System.out.println(queue.poll());
//        System.out.println(queue.poll());
//        System.out.println(queue.poll());
//        System.out.println(queue.remove());
//        System.out.println(queue.remove());
//        System.out.println(queue.remove());

        // 从队首取得元素，不删除
        System.out.println(queue.peek());
        System.out.println(queue.peek());
        System.out.println(queue.peek());
        System.out.println(queue.peek());
    }
}
