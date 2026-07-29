package common;

import java.util.Scanner;

public class ClimbingStairs {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Nth num : ");
        int n = sc.nextInt();
        System.out.println(countWays(n));
    }

    static int countWays(int n) {
        if (n <= 1)
            return 1;

        int prev1 = 1, prev2 = 1;

        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}