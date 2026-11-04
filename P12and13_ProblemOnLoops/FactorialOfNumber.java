/*
Write a program to calculate the factorial of a given number.
Example 1 :
Input: n = 5
Output: 120
Example 2:
Input: n = 4
Output: 24
 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class FactorialOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        for(int i = 1; i<=n; i++) {
            fact = fact * i;

          //  System.out.println("Factorial of " + n + " is --> " + fact);
            //It is inside the for loop , uses to know print each and every step.....
        }
        System.out.println("Factorial of " + n + " is --> " + fact);

        // It is Inside main method use to print the final value...

    }
}
