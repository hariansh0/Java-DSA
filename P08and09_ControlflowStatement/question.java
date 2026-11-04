package P08and09_ControlflowStatement;
import java.util.Scanner;

public class question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=11, y=22;
        if(x++ == 11 || ++y == 23){
            System.out.println(x + y); // " " Double quotes space k liye use hua hai
        }else{
            System.out.println(x + " " + y);
        }

    }
}
