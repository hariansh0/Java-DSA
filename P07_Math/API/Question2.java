package P07_Math.API;
/*
Accept the lengths of the three sides of a triangle. Calculate the
area using Heron's formula and print it.
Example 1 :
Input: s1 = 5, s2 = 7, s3 = 9
Output: Area: 17.412 sq units
 */
import java.util.Scanner;
public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("s1");
        double s1 = sc.nextDouble();
        System.out.println("s2");
        double s2 = sc.nextDouble();
        System.out.println("s3");
        double s3 = sc.nextDouble();

        double s = (s1 + s2 + s3)/2;

        double Area = Math.sqrt(s*(s-s1)*(s-s2)*(s-s3));
        System.out.printf("%.3f sq units",Area);
    }

}
// yha print printf bss ache se designing k liye use hua hai
// output me tmhe 17.412 sq units chahiye tha
// esliye printf "%.3f sq units" 3f = keval 3digit decimal k baad print karna