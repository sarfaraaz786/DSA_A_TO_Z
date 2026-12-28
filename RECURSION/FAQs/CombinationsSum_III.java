
import java.util.ArrayList;
import java.util.List;

public class CombinationsSum_III {
    void generate(int[] nums, int index, List<Integer> current, List<List<Integer>> ans, int k, int n) {

    
        // Base case
        if(current.size() == k) {
            if(n == 0) {
                ans.add(new ArrayList<>(current));
            }

            return;
        }

        // It will handle index out of bound error
        if(index >= nums.length) return;

        // include
        if(nums[index] <= n) {
            current.add(nums[index]);
            generate(nums, index+1, current, ans, k, n-nums[index]);
            current.remove(current.size() - 1);
        }

        // exclude
        generate(nums, index+1, current, ans, k, n);
    }
    List<List<Integer>> combinationsSum3(int k, int n) {
        int[] nums = {1,2,3,4,5,6,7,8,9};
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int index = 0;

        generate(nums, index, current, ans, k, n);
        return ans;
    }
    void main() {
        int n = 7;
        int k = 3;

        List<List<Integer>> ans = combinationsSum3(k,n);
        IO.print(ans.toString());
    }
}
