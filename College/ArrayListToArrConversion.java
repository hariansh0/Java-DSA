package College;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListToArrConversion {
    public static void main(String[] args) {
        ArrayList<Integer> ArrLis = new ArrayList<>();
        ArrLis.add(32);
        ArrLis.add(67);
        ArrLis.add(97);
        ArrLis.add(100);
        System.out.println("ArrayList:" + ArrLis);
        Object[]arr = ArrLis.toArray();
        System.out.println("Element of ArrayList" + " as a Array: " + Arrays.toString(arr));
    }
}
