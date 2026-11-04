package College;

import java.awt.datatransfer.StringSelection;
import java.util.Iterator;
import java.util.Stack;

public class Stack1 {
    static <Strings> void main(String[] args) {
        Stack<String> stack = new Stack<String>();
        stack.push("Ansh");
        stack.push("Ankul");
        stack.push("Raj");
        stack.push("Garima");
        stack.push("Vanshika");
        stack.pop();
        Iterator<Strings> itr = (Iterator<Strings>) stack.iterator();
        while (itr.hasNext()){
            System.out.println(itr.next());
        }

    }
}
