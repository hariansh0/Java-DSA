package College;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JavaProgramusingSubList {
    public static void main(String[] args) {
        ArrayList<String>names = new ArrayList<>(Arrays.asList("abs", "gfh", "hfgf", "hfgh"));
        System.out.println("Original List:" + names);
// create subList from Index
        List<String> sub = names.subList(1,4);
        System.out.println("Sub List:" + sub);
    }
}
