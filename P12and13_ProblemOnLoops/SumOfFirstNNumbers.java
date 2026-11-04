/*
Write a program to calculate the sum of the first 'n' natural
numbers.
Input: n =5
Output: Sum of the first 5 natural numbers: 15

 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;;

public class SumOfFirstNNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i<=n; i++) {
            sum = sum + i;

        }
        System.out.println("Sum of the natural number : " + sum );
    }
}
