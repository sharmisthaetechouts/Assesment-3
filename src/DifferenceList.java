
import java.util.*;
public class DifferenceList {
    public static void main(String[] args) {
        List<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(32);
        List<Integer>list2=new ArrayList<>();
        list2.add(14);
        list2.add(2);
        list2.add(6);
        list1.removeAll(list2); //Removes from this list all of its elements that are contained in the specified collection
        System.out.println(list1);
    }
}
