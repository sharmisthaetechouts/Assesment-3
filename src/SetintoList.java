import java.util.*;
public class SetintoList {
    public static void main(String[] args) {
        Set<Integer>set=new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        System.out.println(set);
        List<Integer>list=new ArrayList<>(set);
        System.out.println(list);

    }
}
