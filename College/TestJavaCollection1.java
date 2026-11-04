package College;//import java.util.*; jitne bhi class aur package hote hai ek baar me hi applied ho jata hai
import java.util.ArrayList; // Upar wale akele ko comment out krne me yeh sab import krne ki need ni rhegi
import java.util.Iterator;

public class TestJavaCollection1 {
    public static void main(String[] args) {
        ArrayList<String>list=new ArrayList<String>();
        list.add("Ravi");
        list.add("Raj");
        list.add("Ravi");
        list.add("Vijay");
        Iterator itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
