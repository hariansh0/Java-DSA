/*
Compute th sum of even numbers and the sum of odd numbers up to n.
Input n = 10
Output : Even = 30 , Odd = 25
 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class SumOfEvenandOddSeprately {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int EvenSum = 0, OddSum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) EvenSum = EvenSum + i;
            else OddSum += i;
        }
        System.out.println(" Even = " + EvenSum);
        System.out.println(" Odd = " + OddSum);
    }
}
