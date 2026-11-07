package day261107;

/**
 * https://liaoxuefeng.com/books/java/collection/deque/index.html
 */

import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {

    public static void main(String[] args) {
        // 双端队列 - 增加元素，删除元素 操作是 O(1)
        Deque<String> deque = new LinkedList<>();

//        deque.offer("a");
//        deque.offer("b");
//        // ["a", "b"]

        // 操作队首
        deque.addFirst("a");
        deque.addFirst("b");
        // ["b", "a"]

//        System.out.println(deque.poll()); // b
//        System.out.println(deque.poll()); // a

        // 操作队尾
        deque.addLast("c");
        deque.addLast("d");
        // ["b", "a", "c", "d"]

        System.out.println(deque.poll());
        System.out.println(deque.pollLast());
        System.out.println(deque.toString());
    }

}
