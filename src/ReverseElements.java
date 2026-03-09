import java.util.*;
public class ReverseElements {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(32);
        System.out.println(list1);
        Collections.reverse(list1);
        System.out.println(list1);
    };
}
