/*
Accept a day number between 1 and 7. Print the corresponding
day name. For day number out of range print “WRONG INPUT”
Input : Day 1
Output: Monday
*/
package P08and09_ControlflowStatement;
import java.util.Scanner;
public class question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter day Number");
        int day = sc.nextInt();
         if(day==1) {
             System.out.println("Monday");
         }else if (day==2) {
             System.out.println("Tuesday");
         } else if (day==3) {
             System.out.println("Wednesday");
         } else if (day==4) {
             System.out.println("Thursday");
         } else if (day==5) {
             System.out.println("Friday");
         } else if (day==6) {
             System.out.println("Saturday");
         } else if (day==7) {
             System.out.println("Sunday");
         }else { System.out.println("Wrong Input");

         }

    }
}

