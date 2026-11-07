package day261107;

/**
 * https://liaoxuefeng.com/books/java/collection/priority-queue/index.html
 */

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {


    static class DefaultComparator implements Comparator<String> {

        /**
         * @param lhs the first object to be compared.
         * @param rhs the second object to be compared.
         * @return 如果返回值是 -1, 那么 lhs 的优先级高； 返回 1, 代表右边 rhs 的优先级高
         */
        @Override
        public int compare(String lhs, String rhs/*right hand string*/) {

            if (lhs.equals(rhs)) {
                return 0;
            }

            /**
             * 对 PriorityQueueDemo.java 进行了比较的优化，更加严谨：
             * 让 pear 优先级最高，其他单词按照字母顺序排序。
             */
            if (lhs.equals("pear")) {
                return -1;
            } else if (rhs.equals("pear")) {
                return 1;
            } else {
                return lhs.compareTo(rhs);
            }
        }
    }

    public static void main(String[] args) {
        // 默认的优先级是按照字母顺序排列，- 增加元素，删除元素 操作是 O(log n)
        Queue<String> q = new PriorityQueue<>(new DefaultComparator());
        // 添加 3 个元素到队列:
        q.offer("apple");
        q.offer("pear");
        q.offer("banana");

//        System.out.println(q.poll()); // apple
//        System.out.println(q.poll()); // banana
//        System.out.println(q.poll()); // pear
//        System.out.println(q.poll()); // null,因为队列为空

        System.out.println(q.poll()); // pear: 因为 pear 的优先级是最高的！
        System.out.println(q.poll()); // apple
        System.out.println(q.poll()); // banana
        System.out.println(q.poll()); // null,因为队列为空

    }
}
