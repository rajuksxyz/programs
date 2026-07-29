package dynamic;

import java.util.ArrayList;
import java.util.List;

public class MinimumSumPathTriangle {

    public static void main(String[] args) {

        List<List<Integer>> triangle = new ArrayList<>(){};
        triangle.add(List.of(3));
        triangle.add(List.of(6, 9));
        triangle.add(List.of(8, 7, 1));
        triangle.add(List.of(9, 6, 8, 2));

        int sum = (triangle.getFirst()).getFirst();
        for(int i=1; i<triangle.size(); i++){
            for(int j=0; j<triangle.get(i).size() - 1; j++){
                sum += Math.min(triangle.get(i).get(j), triangle.get(i).get(j+1));
            }
        }
        System.out.println(sum);
    }


}
