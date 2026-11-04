/*                     Shallow Copy

*/
package P21_MediumProblemOnArray;

import java.util.Arrays;
import java.util.Scanner;

public class question2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int arr[] = {10,20,30,40,50};
        int temp[] = arr;
        temp[0] = 70;
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(temp));
    }
}
