/*
Write a program that accepts the size of an array 'n' from the
user, creates an array nums of size 'n', takes 'n' inputs into the
array, and then prints the sum and mean of all elements.
Example 1 :
Input: n = 5, nums = [10, 15, 20, 25, 30]
Output: Sum = 100, Mean = 20.0
Example 2 :
Input: n = 2, nums = [1, 8]
Output: Sum = 9, Mean = 4.5

Constraints:
· 1 <= n <= 1000
· 1 <= nums[i] <= 1000
 */
package P20_BasicArrayProblem;

import java.util.Scanner;

public class Question1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int sum = 0;

        for(int i = 0; i< arr.length; i++){
            System.out.println((i+1) + "th element");
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        System.out.println("Sum = " + sum);
    }
}
