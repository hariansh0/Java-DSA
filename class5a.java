/* Accept numbers and print sum
Take two integers  a & b  from user. Print their sum on the console with
the appropriate message and values.
Example 1 :
Input: a = 5, b = 7
Output: Sum of 5 & 7 is 12
 */
import java.util.Scanner;
public class class5a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = sc.nextInt();
        System.out.println("Enter another number");
        int b = sc.nextInt();
        System.out.println(" Sum of " + a + " & " + b + " is " + (a+b));

    }
}
