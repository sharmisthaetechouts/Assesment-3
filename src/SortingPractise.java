import java.util.*;

public class SortingPractise {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(3);
        list.add(5);
        list.add(5);
        Collections.sort(list);
        System.out.println("Ascending order "+list);

        Collections.sort(list,Collections.reverseOrder());
        System.out.println("Descending order"+list);




    }
}
