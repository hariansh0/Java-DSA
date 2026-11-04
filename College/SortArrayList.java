package College;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list  = new ArrayList<>(Arrays.asList(10,20,30,40,50));
        System.out.println("Original List" + list);
        list.remove(Integer.valueOf(30));
        System.out.println("After remove()" + list);

        List<Integer> numbers = (Arrays.asList(10,50));
        list.removeAll(numbers);
        System.out.println("After removeAll():" + list);
        list.clear();
        System.out.println("After clear():" + list);
        System.out.println("isEmpty():" + list.isEmpty());
    }
}
