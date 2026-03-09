import java.util.*;
public class CompareList {

    public static void main(String[] args) {
        List<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(32);
        List<Integer>list2=new ArrayList<>();
        list2.add(14);
        list2.add(2);
        list2.add(6);

        if(list1.contains(list2)){
            System.out.println("It contains");
        }else{
            System.out.println("It does not");
        }

    }
}
