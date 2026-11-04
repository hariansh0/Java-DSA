package P20_BasicArrayProblem;

import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            boolean isSorted = true;
            int arr[] = {10,20,30,40,50,5,11};

            for(int i=0; i< arr.length-1; i++){
               if(arr[i+1]<arr[i]){
                   isSorted = false;
                   break;
               }

            }
        System.out.println(isSorted?"sorted" : "Not sorted");

    }
}
