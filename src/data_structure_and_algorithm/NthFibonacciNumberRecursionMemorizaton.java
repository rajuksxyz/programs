package data_structure_and_algorithm;

import java.util.Scanner;

public class NthFibonacciNumberRecursionMemorizaton {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth num : ");
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        arr[0] = 0;
        arr[1] = 1;
        System.out.println(nthFib(n, arr));
    }

    private static int nthFib(int n, int[] arr) {
        if((n) < 2 || arr[n] != 0)
            return arr[n];
       return arr[n] = nthFib(n-1, arr) + nthFib(n-2, arr);
    }

}


