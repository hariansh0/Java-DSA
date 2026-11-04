package College;

import java.sql.Array;
import java.util.ArrayList;

public class GETandSET {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        al.add("Mango");
        al.add("Apples");
        al.add("Grapes");
        al.add("Banana");
        // acessing element
        System.out.println("Returning element:"+ al.get(1));
        //change the element
        al.set(1,"Dates");
        for(String fruit:al){
            System.out.println(fruit);

        }
    }
}
