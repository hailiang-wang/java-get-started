package day261016;


import java.util.*;

public class Main {

    public static void runSomething(final Movementable obj) {
        obj.run(1, 3);
    }

    public static void main(String[] args) {

        // horse 是 Horse 实例/ Instance; Horse 是菜谱，horse 是按照菜谱制作出来的一个实际的一盘菜
        Horse horse = new Horse();
        Movementable dog = new Dog();

        Set<String> s1 = new HashSet<>();
        HashSet<String> s2 = new HashSet<>();

        runSomething(horse);
        runSomething(dog);

        List<String> lis1 = new ArrayList<>();
        List<String> lis2 = new LinkedList<>();
        lis1.add("a"); // 只能存储值
        lis2.add("a");

//        Map<String, Integer> studentsAge = new TreeMap<>();
//        studentsAge.put("李四", 20); // 可以存储键值对
//        studentsAge.put("张三", 20); // 可以存储键值对
//        studentsAge.put("王五", 20); // 可以存储键值对
//
//        for(String key: studentsAge.keySet()){
//          System.out.println(key);
//        }

        /**
         * Map 对象最主要的应用场景，是查找键，和取得值。而不是遍历它！！！
         * 因为，为了效率，就舍弃了遍历的时候的顺序。
         * 但是，如果要保证遍历的顺序，就可以使用 TreeMap, 但是牺牲了遍历时候的速度，因为 TreeMap 遍历时和存储时，要排序。
         */
        Map<String, Integer> studentsAge2 = new HashMap<>();
        studentsAge2.put("王五", 20); // 可以存储键值对
        studentsAge2.put("张三", 20); // 可以存储键值对
        studentsAge2.put("李四", 20); // 可以存储键值对

//        for(String key: studentsAge2.keySet()){
//          System.out.println(key);
//        }

        if (studentsAge2.containsKey("张三")) {
            System.out.println("张三的年龄：" + studentsAge2.get("张三"));
        }

        EnumMap<ComputerType, Integer> computers = new EnumMap<>(ComputerType.class);
        computers.put(ComputerType.NOTEBOOK, 3000);
        computers.put(ComputerType.DESKTOP, 5000);

        computers.get(ComputerType.DESKTOP);

        System.out.println("Collection/Set");
        Set<String> totalStudents = new HashSet<>();
        totalStudents.add("张三");
        totalStudents.add("李四");
        totalStudents.add("王五");
        totalStudents.add("王二");

        Set<String> submittedStudents = new HashSet<>();
        submittedStudents.add("张三");
        submittedStudents.add("李四");

//        for(String s: set1){
//            System.out.println(s);
//        }

        if (submittedStudents.contains("张三")) {
            System.out.println("张三交过作业了");
        } else {
            System.out.println("张三没有交过作业了");
        }

        //  set 求补集
        Set<String> unsubmittedStudents = new HashSet<>(totalStudents);
        unsubmittedStudents.removeAll(submittedStudents);
        System.out.println("没有交过作业的同学：");
        for (String s : unsubmittedStudents) {
            System.out.println(s);
        }
    }
}
