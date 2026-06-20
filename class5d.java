     // For printing char in scanner...
import java.util.Scanner;
public class class5d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Gender m/f");
     char gender = sc.next().charAt(0);// dekho agr next() lg rha toh console me Male is Male likhoge chartAt(n) toh 'n' me tmhe (0 to 3) value lene hogi kyuki male ka syntax h 0=m and e=3
        System.out.println("data =" + gender); // agr sc.nextLong rhe "Male is Male" charAt(n) n me (0to9) value put kar sakte ho

        // jo bhi index no. put karoge wahi wala character ka letter print ho jayega
    }
}
