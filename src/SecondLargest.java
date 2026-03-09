
import java.util.*;

public class SecondLargest {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(5);
        list.add(18);
        list.add(90);
        list.add(5);
        list.add(8);
        Collections.sort(list);
        int result=list.get(list.size()-2);
        System.out.println(result);


    }
}
