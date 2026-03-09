import java.util.*;
public class IntersectionLists {
    public static void main(String[] args) {
        List<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(32);
        List<Integer>list2=new ArrayList<>();
        list2.add(14);
        list2.add(2);
        list2.add(6);
        //to find the intersectionie common elemnt we have a bulit in method ie retainAll
        list1.retainAll(list2);//removes from this list all of its elements that are not contained in the specified collection.
        System.out.println(list1);

    }
}
