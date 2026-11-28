package day261114;

import java.util.*;

public class ArraysDemo {

    // Big O ? --> O(n*m)
    public void returnQueueLength2(final ArrayDeque<Integer> queue /* queue length = n */, final ArrayDeque<Integer> queue2 /* queue length = m */) {

        // Code Block 1 - Big O - O(n)
        for (int i = 0; i < queue.size(); i++) {
            System.out.println(queue.peek());
        }

        // Code Block 2 - Big O - O(n * m)
        for (int i = 0; i < queue.size(); i++) {
            for (int j = 0; j < queue2.size(); j++) {
                System.out.println(queue2.peek());
            }
        }
    }

    // Big O ? --> O(n^2)
    public void returnQueueLength(final ArrayDeque<Integer> queue) {

        // Code Block 1 - Big O - O(n)
        for (int i = 0; i < queue.size(); i++) {
            System.out.println(queue.peek());
        }

        // Code Block 2 - Big O - O(n^2)
        for (int i = 0; i < queue.size(); i++) {
            for (int j = 0; j < queue.size(); j++) {
                System.out.println(queue.peek());
            }
        }
    }

    public static void main(String[] args) {

        // 将 Array 使用 sort 进行排序
        List<String> lis = new ArrayList<>();
        lis.add("a");
        lis.add("0");
        lis.add("c");
        lis.add("ac");
        lis.add("ab");

        String[] ss = lis.toArray(new String[0]);

        System.out.println(Arrays.stream(ss).toList());
        Arrays.sort(ss);
        System.out.println(Arrays.stream(ss).toList());

        // 使用 Collections 对 ArrayList 进行排序
        Collections.sort(lis);
        System.out.println(lis);


    }
}
