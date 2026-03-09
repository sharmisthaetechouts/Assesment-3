
import java.util.*;

public class RemoveDuplicate {
    public static void main(String[] args) {
      List<Integer>list=new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(3);
      list.add(2);
      list.add(3);
      list.add(5);
      list.add(5);
      Set<Integer>set=new HashSet<>(list); //storing the list into set as set does not allow  duplicates
       System.out.println(set);





    }
}
