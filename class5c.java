/*      Read text from user
Accept  String name & int age from the user using Scanner API
and print in following manner.
Example 1 :
Input: name = “Shery”, age = 12
Output:Hello Shery, you are 12 years old
*/
import java.util.Scanner;
public class class5c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("name");
        String name = sc.nextLine();
        System.out.println("Age");
        int age = sc.nextInt();
        System.out.println(" Hello " +  name + ","  + " you are " +  age  + " years old ");
    }



}
