// LEETCODE: 40
import java.util.ArrayList;
import java.util.Arrays;

public class Combinational_Sum_II {

    void uniqueCombinations(int[] candidates, int index, int target, ArrayList<Integer> current, ArrayList<ArrayList<Integer>> ans) {
        // base case
        if(target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for(int i=index;i<candidates.length;i++) {
            if(i > index && candidates[i] == candidates[i-1]) continue;
            if(candidates[i] > target) break;

            current.add(candidates[i]);
            uniqueCombinations(candidates, i+1, target-candidates[i], current, ans);
            current.remove(current.size() - 1);
        }
    }
    ArrayList<ArrayList<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        int index = 0;
        uniqueCombinations(candidates, index, target, current, ans);
        return  ans;
    }
    void main() {
        int candidates[] = {10,1,2,7,6,1,5};
        int target = 8;

        ArrayList<ArrayList<Integer>> ans = combinationSum2(candidates, target);
        IO.print(ans.toString());
    }
}

