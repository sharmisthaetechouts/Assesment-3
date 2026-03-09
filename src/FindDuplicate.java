import java.util.*;

public class FindDuplicate {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        HashSet<Integer> set=new HashSet<>();
        for(Integer l:list){
            if(!set.add(l)){
                System.out.println(set);
            }
        }


    }
}
