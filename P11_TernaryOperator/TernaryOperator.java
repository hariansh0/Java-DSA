package P11_TernaryOperator;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int max;

        max = a > b ? a:b;

        /*
        if(a>b){
            max = a;
        }else{
            max = b;
        }
         */

        System.out.println(max);
    }
}
