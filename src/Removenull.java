import java.util.*;
public class Removenull {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(null);
        list1.add(null);
        System.out.println(list1);
        for(Integer i:list1){
            if(i==null){
                list1.remove(i);
            }
        }
        System.out.println(list1);
    }

}
