/*
ay deep copy
Accept an array nums of size n and make a duplicate array of
nums, temp.
Print all the elements of temp.
Example 1 :
Input: n = 5, nums = [1, 2, 3, 4, 5]
Output: [1, 2, 3, 4, 5]
Example 2 :
Input: n = 4, nums = [5, 2, 8, 4]
Output: [5, 2, 8, 4]

Constraints:
 · 1 <= n <= 1000
 · -1000 <= nums[i] <= 100

 */
package P21_MediumProblemOnArray;

import java.util.Arrays;
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Element size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter Elemments");
            arr[i] = sc.nextInt();
        }
        int temp[] = new int[n];
        for(int i=0; i<n; i++){
            temp[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(temp));
     }
}
