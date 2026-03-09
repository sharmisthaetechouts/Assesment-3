import java.util.*;

public class MergeArraylist {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        List<Integer> list2=new ArrayList<>();
        list2.add(4);
        list2.add(5);
        list2.add(6);
        list2.add(7);

        Set<Integer>obj1=new HashSet<Integer>();
        obj1.addAll(list);
        obj1.addAll(list2);

        System.out.println(obj1);

    }
}
