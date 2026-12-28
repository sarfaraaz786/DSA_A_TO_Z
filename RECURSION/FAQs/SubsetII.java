// LEETCODE: 90
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetII {
    void getUniqueSubSet(int[] nums, int index, List<Integer> current, List<List<Integer>> ans) {

        if(index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // include
        current.add(nums[index]);
        getUniqueSubSet(nums, index+1, current, ans);
        current.remove(current.size() - 1);

        while(index + 1 < nums.length && nums[index] == nums[index + 1]) {
            index++;
        }

        // exclude
        getUniqueSubSet(nums, index+1, current, ans);
    }
    List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int index = 0;

        getUniqueSubSet(nums, index, current, ans);

        return ans;
    }
    void main() {
        int nums[] = {2,1,2};

        List<List<Integer>> ans = subsetsWithDup(nums);

        IO.print(ans.toString());
    }
}
