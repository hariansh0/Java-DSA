/*
Write a program to find the greatest element in a given array and
print its index..
Example 1 :
Input: n = 5, nums = [10, 5, 2, 37, 8]
Output:Greatest number is 37 at index 3

Constraints: Constraints:
1 <= n <= 1000
-1000 <= nums[i] <= 1000.
 */
package P20_BasicArrayProblem;

import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        int max = arr[0], index = 0;

        for(int i=0; i< arr.length; i++){
            System.out.println((i + 1) + "th element");
            arr[i] = sc.nextInt();
            if (max<arr[i]) {
                max = arr[i];
                index = i;
            }
        }
        System.out.println("Greatest number is " + max + " at index " + index);


    }
}
