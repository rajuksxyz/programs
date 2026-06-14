package recursion;

import java.util.Scanner;

public class NthFibonacciNumberRecursion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth num : ");
        int n = sc.nextInt();
        System.out.println(nthFib(n));
    }

    private static int nthFib(int n) {
        if (n < 2) {
            return n;
        }
        return nthFib(n-1) + nthFib(n-2);
    }

}
