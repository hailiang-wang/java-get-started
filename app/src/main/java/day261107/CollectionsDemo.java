package day261107;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsDemo {

    public static void main(String[] args) {
        // Collection: List(ArrayList, LinkedList, ...), Set(HashSet, TreeSet), Queue(?)
        List<String> lis1 = new ArrayList<>();
        lis1.add("s");

        for(final String s: lis1){
            System.out.println(s);
        }
        lis1.removeFirst();
        lis1.removeFirst();


        // Map: HashMap, TreeMap
        Map<String, Integer> studentsScore = new HashMap<>();
        studentsScore.put("DYH", 80);
        studentsScore.put("DYA", 80);
    }

}
