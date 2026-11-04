package P20_BasicArrayProblem;

import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[]{19,34,22,4,67,55};
        int Greatest = Math.max(arr[0],arr[1]);
        int SecondGreatest = Math.min(arr[0],arr[1]);

        for(int i=2; i<arr.length; i++) {
            if(arr[i]>Greatest) {
                SecondGreatest = Greatest;
                Greatest = arr[i];
            }else if (arr[i]>SecondGreatest && arr[i]<Greatest){
                SecondGreatest = arr[i];
            }

        }
        System.out.println(" Second Greatest Number is " + SecondGreatest  );

    }
}
