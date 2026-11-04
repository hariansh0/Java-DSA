package P07_Math.API;

import java.util.Scanner;

/*
Compound Interest
Accept the principal amount, the rate of interest, and the time
period in years. Calculate & print compound interest.
Example 1 :
Input: principal = 1000.0, rate = 5.0, time = 3
Output: $157.63
Hints:
 · Use Math.pow()
 formula  CP = A-P
  P* (1 + r/100) power n - P
 */
public class Question  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int n = sc.nextInt();
        double r = sc.nextDouble();

        double amount = p*Math.pow(1+r/100,n);
        System.out.println(amount-p);



    }
}
