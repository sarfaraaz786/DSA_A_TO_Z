// GFG

int maxLength(int[] nums) {
    int maxLen = 0;
    int sum = 0;
    HashMap<Integer,Integer> map = new HashMap<>();

    for(int i=0;i<nums.length;i++) {
        sum += nums[i];
        if(sum == 0) {
            maxLen = Math.max(maxLen, i+1);
        }

        if(map.containsKey(sum)) {
            int len = i - map.get(sum);
            maxLen = Math.max(len, maxLen);
        }

        if(!map.containsKey(sum)) {
            map.put(sum,i);
        }
    }

    return maxLen;
}
void main() {
    int nums[] = {15,-2,2,-8,1,7,10,23};
    int maxLen = maxLength(nums);

    // System.err.println("");
    IO.print(maxLen);
}
