import java.util.*;

public class ConvertListintoSet {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(3);
        System.out.println(list);
        Set<Integer>set=new HashSet<>(list);
        System.out.println(set);

    }
}
