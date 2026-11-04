/*  Automorphic Number
n is automorphic number if it's square ends with n itself.

Input n = 25
Output = 25 is Automorphic (25sq. = 625) last two digit 25

 */
package P12and13_ProblemOnLoops.WhileLoopQuestions;

import java.util.Scanner;

public class WhileLoop10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int copy = n;
        // count no. of digits....
        int count = 0;
        while(copy>0){
            count++;
            copy= copy/10;
        }
        int square = n*n;
        int power = (int)Math.pow(10,count);
        if (square % power == n) {
            System.out.println("Automorphic");
        }else{
            System.out.println("Not Automorphic");
        }

    }
}
