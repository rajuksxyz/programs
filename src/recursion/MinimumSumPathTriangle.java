package recursion;

/*
Minimum Sum Path in a Triangle
Last Updated :
        21 Jan, 2026
Given a triangular array triangle[], find the minimum path sum from top to bottom. We start from the first cell in the first row, and at each step, we can move to one of the two adjacent cells in the next row — that is, if we are at index i in the current row, we can move to either index i or i + 1 in the next row.

The triangular array contains 1 cell in 1st row, 2 cells in 2nd row and so on.

        nput: triangle[][] =  [[2],
        [3, 7],
        [8, 5, 6],
        [6, 1, 9, 3]]
Output: 11
Explanation : The path is 2 -> 3 -> 5 -> 1, which results in a minimum sum of 2 + 3 + 5 + 1 = 11.

Input: triangle[][] =  [[3],
        [6, 9],
        [8, 7, 1],
        [9, 6, 8, 2]]
Output: 15
Explanation: The path is 3 -> 9 -> 1 -> 2, which results in a minimum sum of 3 + 9 + 1 + 2 = 15.
        */

import java.util.ArrayList;
import java.util.List;

public class MinimumSumPathTriangle {

    public static void main(String[] args) {

        List<List<Integer>> triangle = new ArrayList<>(){};
        triangle.add(List.of(3));
        triangle.add(List.of(6, 9));
        triangle.add(List.of(8, 7, 1));
        triangle.add(List.of(9, 6, 8, 2));
        System.out.println(minSumPathRec(triangle, 0, 0));

    }

    public static int minSumPathRec(List<List<Integer>> triangle , int i, int j ){
        if(i == triangle.size())
            return 0;
        return triangle.get(i).get(j) + Math.min(minSumPathRec(triangle, i+1, j), minSumPathRec(triangle, i+1, j+1));
    }
}