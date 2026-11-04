package P19_IntroductionAndMemoryArchitectureOfArray;

import java.util.Scanner;

public class demo1 {
    public static void main(String[] args) {
       /* int []arr = new int[5];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;
        System.out.println(arr[3]);

        */

        //2. For maximum arr size

        /* Scanner sc = new Scanner(System.in);
        int[]arr = new int[5];

        System.out.println("Enter the value");

         for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

       */

//3.   Another way to print data via Array

        Scanner sc = new Scanner(System.in);
        int[]arr = new int[]{10,20,30,40,50};

       // for (int i=0; i< arr.length; i++){
        // or 1 one more way known as Enhance for loop...
        //   array ka datatype : name of arr

        for(int temp:arr ){

            System.out.print(temp + " ");


        }


    }
}
