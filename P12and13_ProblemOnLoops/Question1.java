/*
Natural numbers - 1 to N & N to 1
Write a program to print all natural numbers up to a given limit 'n'.
Example 1 :
Input: n = 5
Output: 1 2 3 4 5
 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*
      int n = sc.nextInt();
        for(int i = 1; i<=n; i++) {
            System.out.print(i + " ");  For non-reversing
       */

        // Reversing Number
        int n = sc.nextInt();
        for(int i = n; i>=1; i--) {
            System.out.print(i + " ");

        }
    }
}
