/*
Accept two numbers and determine which one is greater. Print the
greatest number.
Example 1 :
Input: a = 9, b = 12
Output: 12
Example 2:
Input: a = 100, b = 67
Output: 100
 */
package P08and09_ControlflowStatement;

import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Int a");
    int a = sc.nextInt();
        System.out.println("Int b");
    int b = sc.nextInt();
    if(a>b) System.out.println("a is greater than b" );
    else System.out.println("b is greater than a");

    }
}
