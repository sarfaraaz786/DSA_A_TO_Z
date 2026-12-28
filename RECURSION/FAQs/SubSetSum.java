// TUF
import java.util.ArrayList;
import java.util.List;

public class SubSetSum {
    void getSubSetSum(int[] nums, int index, int sum, List<Integer> ans) {

        if(index == nums.length) {
            ans.add(sum);
            return;
        }
        // Pick 
        sum += nums[index];
        getSubSetSum(nums, index+1, sum, ans);
        sum -= nums[index];

        // not pick
        getSubSetSum(nums, index+1, sum, ans);
    }
    List<Integer> subsetSum(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int sum = 0;
        int index = 0;
        getSubSetSum(nums, index, sum, ans);

        return ans;

    }
    void main() {
        // int[] nums = {5, 2, 1};
        int[] nums = {2,3};
        List<Integer> ans = subsetSum(nums);

        IO.print(ans.toString());
    }
}
