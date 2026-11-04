/*
Sum of the Input
Input:- 4567674
Output:- 39
 */
package P12and13_ProblemOnLoops.WhileLoopQuestions;

import java.util.Scanner;

public class Whileloop8start {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n!=0){
            int dig = n%10;
            sum+= dig;
            n = n/10;
        }
        System.out.println(sum);

    }
}
