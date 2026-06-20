/*In this challenge, you must read an integer, a double, and a String from stdin, then print the values according to the instructions in the Output Format section below. To make the problem a little easier, a portion of the code is provided for you in the editor.

Note: We recommend completing Java Stdin and Stdout I before attempting this challenge.

Input Format

There are three lines of input:

The first line contains an integer.
The second line contains a double.
The third line contains a String.
Output Format

There are three lines of output:

On the first line, print String: followed by the unaltered String read from stdin.
On the second line, print Double: followed by the unaltered double read from stdin.
On the third line, print Int: followed by the unaltered integer read from stdin.
To make the problem easier, a portion of the code is already provided in the editor.

Note: If you use the nextLine() method immediately following the nextInt() method, recall that nextInt() reads integer tokens; because of this, the last newline character for that line of integer input is still queued in the input buffer and the next nextLine() will be reading the remainder of the integer line (which is empty).

Sample Input

42
3.1415
Welcome to HackerRank's Java tutorials!
Sample Output

String: Welcome to HackerRank's Java tutorials!
Double: 3.1415
Int: 42
Language
Java 7
More
123456101415161718192013121178921
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         int i = scanner.nextInt();
         double d = scanner.nextDouble();
         scanner.nextLine();
        String s = scanner.nextLine();

Line: 9 Col: 29

Test against custom input
Congratulations!

You have passed the sample test cases. Click the submit button to run your code against all the test cases.


Sample Test case 0

Sample Test case 1
Input (stdin)
42
3.1415
Welcome to HackerRank's Java tutorials!
Your Output (stdout)
String: Welcome to HackerRank's Java tutorials!
Double: 3.1415
Int: 42
Expected Output
String: Welcome to HackerRank's Java tutorials!
Double: 3.1415
Int: 42
 */
import java.util.Scanner;
public class Hackerrank {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print a number"); // question solving pplatform me sout ni likhna pdta
        int i = scanner.nextInt();
        System.out.println("Print a decimal value");
        double d = scanner.nextDouble();
        scanner.nextLine();//मान लीजिए यूजर कीबोर्ड पर टाइप करता है 3.1415 और फिर Enter (एंटर) बटन दबाता है। कंप्यूटर के पास इनपुट कुछ इस तरह जाता है:3.1415\n (यहाँ \n का मतलब है वह Enter जो यूजर ने दबाया) use hatane k liye iska use hota hai
        System.out.println("Print a data");
        String s = scanner.nextLine();
        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
