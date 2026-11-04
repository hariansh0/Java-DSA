/*
Write a program to check if a given number is a prime number or
not, considering the following conditions:
A prime number is a positive integer greater than 1, which has
only two positive divisors: 1 and number itself

Input: n = 17
Output: 17 is a prime number

 */
package P12and13_ProblemOnLoops;

import java.util.Scanner;

public class PrimeNumber6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       /*
                    Normal Method:-->
          if(n<=1){
            System.out.println("not prime"); // 1 is not prime number
        }else {
            int count = 0;
            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.println("prime");
            } else {
                System.out.println(" not Prime Number");
            }
        }
        */

            //       Efficient Method:-->
        if(n<=1) System.out.println("Not prime");
        else if(n==2) System.out.println("prime");
        else if(n%2==0) System.out.println("not prime");
        else{
            boolean isPrime = true;
            for(int i=3; i<=Math.sqrt(n); i+=2 ){
                if(n%i==0) {
                    isPrime = false;
                    break;
                }
            }
            System.out.println(isPrime?"prime":"not prime");
        }

    }

}
