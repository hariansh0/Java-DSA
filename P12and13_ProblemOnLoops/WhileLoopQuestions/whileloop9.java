package P12and13_ProblemOnLoops.WhileLoopQuestions;/*
Reverse the number:-->
Input = 12345
Output = 54321 :--> Not Palindrome

Input = 121
Output = 121 :--> Palindrome/*
package ProblemOnLoops13WhileLoopQuestions;
/*  For Reversing the Input

import java.util.Scanner;

public class whileloop9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number for Execution:");
        int n = sc.nextInt();
        int rev = 0;
        while (n!=0){
            int dig = n % 10;
            rev =(rev*10)+dig;
            n = n/10;
        }
        System.out.println(rev);
    }
}
*/

// For checking the reversing input is palindrome or not

import java.util.Scanner;
public class whileloop9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number for Execution:");
        int n = sc.nextInt();
        int copy = n;
        int rev = 0;
        while (n != 0) {
            int dig = n % 10;
            rev = (rev * 10) + dig;
            n = n / 10;
        }
        System.out.println(rev);
        System.out.println(rev == copy ? "Palindrome" : "Not Palindrome");
    }
}