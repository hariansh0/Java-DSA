/*
Accept a year from the user and determine if it is a leap year or
not based on the leap year conditions.
If the year is evenly divisible by 4, it is a leap year.
If the year is evenly divisible by 100, it is not a leap year, unless:
The year is also evenly divisible by 400, then it is a leap year.
Example 1 :
Input: year = 2024
Output: 2024 is a leap year

Example 2 :
Input: year = 1800
Output: 2021 is not a leap year
 */
package P08and09_ControlflowStatement;
import java.util.Scanner;
public class question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year you want to get details about");
        int year = sc.nextInt();
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0 )) {
                System.out.println("It is a leap yeair");
        }else {
            System.out.println("It is not a leap year");
        }
    }
}
