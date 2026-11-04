/*
Compute a raised to the power b by repeated multiplication.
Example:-->
Input: a = 2, b = 10.
Output: 1024
 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class Powerofnumber7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base (a)");
        int a = sc.nextInt();
        System.out.println("Enter base (b)");
        int b = sc.nextInt();
        long result = 1;
        for(int i = 1; i<=b; i++){
            result = result *  a;
        }
        System.out.println("Output:" + result);
    }

}
