import java.util.ArrayList;
import java.util.List;

public class powerSet {
    void generateSet(int[] nums, int i, List<List<Integer>> ans, List<Integer> result) {
        if(i == nums.length) {
            ans.add(new ArrayList<>(result));
            return;
        }

        result.add(nums[i]);
        generateSet(nums, i+1, ans, result);

        result.remove(result.size() - 1);
        generateSet(nums, i+1, ans, result);
        
        return;

    }
    List<List<Integer>> power_Set(int[] nums) {
        //your code goes here
        List<Integer> result = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        generateSet(nums,0,ans, result);

        return ans;
    }
    void main() {
        int[] nums = {1,2,3};

        List<List<Integer>> ans = power_Set(nums);
        IO.print(ans.toString()); 
    }
}
