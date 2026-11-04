/*
Write a program to print factors of a given number
Example 1 :
Input: n = 6
Output:1 2 3 6
Example 2:
Input: n = 18
Output: 1 2 3 6 9 18

--> Always remember that koii bhi no. like 18
    Iske factor keval n/2 k pehle ke no. hoge aur khud "n" hoga

   Nii honge N/2+1 se N-1 k beech k number
 */

package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //18
        for(int i = 1; i<=n/2; i++) {
            if(n%i==0) System.out.print( i + " " );
        }
         System.out.print(n + " " ); // khud ko print karane k liye "n" ka use hua hai


    }
}
