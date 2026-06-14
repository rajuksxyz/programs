package data_structure_and_algorithm;

import java.util.Scanner;

public class NthFibonacciBottomUp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth num : ");
        int n = sc.nextInt();
        System.out.println(nthFib(n));
    }

    private static int nthFib(int n) {
        if ((n) < 2)
            return n;
        int[] arr = new int[n+1];
        arr[0]=0;
        arr[1]=1;
        for(int i = 2; i < n; i++){
            if(arr[i] != 0){
              arr[i]= arr[i-1]+ arr[i-2];
            }
        }
        return arr[n];
    }

}
