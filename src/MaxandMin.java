import java.util.*;
public class MaxandMin {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(32);
        list1.add(11);
        list1.add(100);

        int max=Collections.max(list1);
        int min=Collections.min(list1);
        System.out.println(list1);
        System.out.println("The maximum Element is :"+max);
        System.out.println("The minimum elemnet is :"+min);
    }
}
