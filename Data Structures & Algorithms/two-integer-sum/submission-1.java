class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] output = new int[2];
        HashMap<Integer, Integer> vals = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(!vals.containsKey(target - nums[i])){
                vals.put(nums[i], i);
            }
            else{
                output[0] = (int)vals.get(target - nums[i]);
                output[1] = i;
            }
        }
        return output;
    }
}
