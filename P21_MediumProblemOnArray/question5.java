/*                 Right Rotation
Write a program to perform a Right rotation on an array by one
position.
Example 1 :
Input:  n = 5, nums = [1, 2, 3, 4, 5]
Output: [5,1,2,3,4]

Constraints:
 · 1 <= n <= 1000
 · -1000 <= nums[i] <= 1000

 */
package P21_MediumProblemOnArray;

import java.util.Arrays;
import java.util.Scanner;

public class question5 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] arr = {10, 20, 30, 40, 50};
    int temp = arr[arr.length-1];

    for (int i = arr.length-1; i>0; i--) {
        arr[i] = arr[i-1];          // jis value ko assign krte hai woh Left me aaigi
    }
      arr[0] = temp;
    System.out.println(Arrays.toString(arr));


}
}
