/*
Even or Odd Even or Odd
Accept an integer and determine whether it is an even number or
odd. Print the result.
Example 1 :
Input: a = 9
Output: 9 is an odd number

Example 2 :
Input: 24
Output: 24 is a odd number
 */
package P08and09_ControlflowStatement;

import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        if(num % 2 == 0) System.out.println("Number is even..");
        else System.out.println("Number is odd..");


    }
}
