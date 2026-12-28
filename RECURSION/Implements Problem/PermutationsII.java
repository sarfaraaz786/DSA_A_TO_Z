import java.util.ArrayList;

public class PermutationsII {
    void generatePermu(int[] nums, boolean[] visit, ArrayList<Integer> result, ArrayList<ArrayList<Integer>> ans) {
        if(result.size() == nums.length) {
            if(!ans.contains(result)) {
                ans.add(new ArrayList<>(result));
            }
            return;
        }
        for(int i=0;i<nums.length;i++) {
            if(!visit[i]) {
                visit[i] = true; // mark as used
                result.add(nums[i]);

                generatePermu(nums, visit, result, ans); //explore

                // backtrack
                result.remove(result.size() - 1); 
                visit[i] = false;// mark as unused for other possibilites
            }
        }
    }
    ArrayList<ArrayList<Integer>> permute(int[] nums) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();
        
        boolean[] visit = new boolean[nums.length];

        generatePermu(nums, visit, result, ans);

        return ans;

    }
    void main() {
        int[] nums = {1,2,1};

        IO.print(permute(nums).toString());
    }
}
