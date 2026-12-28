// LEETCODE: 39

import java.util.ArrayList;
public class Combinational_Sum {

    void combinations(int[] candidates, int index, int target, ArrayList<Integer> current, ArrayList<ArrayList<Integer>> ans) {
        if(index == candidates.length) {
            if(target == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }
        if(candidates[index] <= target) {
            current.add(candidates[index]);
            combinations(candidates, index, target- candidates[index], current, ans);
            current.remove(current.size() - 1);
        }

        combinations(candidates, index+1, target, current, ans);
        return;
    }
    ArrayList<ArrayList<Integer>> combinationalSum(int[] candidates, int target) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        int index = 0;
        
        combinations(candidates, index, target, current, ans);
        return ans;
    }
    void main() {
        int candidates[] = {2,3,5};
        int target = 8;
        
        ArrayList<ArrayList<Integer>> ans = combinationalSum(candidates, target);
        IO.print(ans.toString());
    }    
}
