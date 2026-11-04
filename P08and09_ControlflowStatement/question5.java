/*
Accept name and age from the user. Check if the user is eligible to
vote.
A valid voter must be 18 years of age.
If eligible, print "Hello [Name], you are a valid voter."
If not eligible, print "Hello [Name], you will be eligible to vote in
(18-age) years."

Example 1 :
Input: name = “Shery”, age = 19
output: Hello Shery, you are a valid voter.
Example 2 :
Input: name = “Simon”, age = 13
Output: Hello Simon, you will be eligible to vote in 5
years.
 */
package P08and09_ControlflowStatement;
import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine(); // Read full line
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println(" Hello " + name + " You are valid voter ");
        } else {
            System.out.println(" Hello, " + name + " you are not valid voter. you will be eligible to vote after " + (18 - age) + " years. ");
        }
    }
}