package common;

import java.util.Scanner;

public class NthFibonacciMatrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth num : ");
        int n = sc.nextInt();
        System.out.println(getNthFib(n));
    }
    private static int getNthFib(int n){
        if(n == 0)
            return 0;
        int[][] m = new int[][]{{1, 1},{1, 0}};
        m = matrixPow(n-1, m);
        return m[0][0];
    }
    private static  int[][] matrixPow(int n, int[][] m){
        if (n == 0) {
            return new int[][]{
                    {1, 0},
                    {0, 1}
            };
        }
        int[][] half = matrixPow(n / 2, m);
        int[][] result = multiplyMatrix(half, half);
        if ((n & 1) == 1)
            result = multiplyMatrix(result, m);

        return result;
    }
    private static int[][] multiplyMatrix(int[][] m1, int[][] m2){
        int p = m1[0][0]*m2[0][0] + m1[0][1]*m2[1][0];
        int q = m1[0][0]*m2[0][1] + m1[0][1]*m2[1][1];
        int r = m1[1][0]*m2[0][0] + m1[1][1]*m2[1][0];
        int s = m1[1][0]*m2[0][1] + m1[1][1]*m2[1][1];
        return new int[][]{{p,q},{r,s}};
    }
}

