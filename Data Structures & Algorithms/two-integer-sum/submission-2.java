class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[2];
        int diff;
        for(int i = 0; i < nums.length; i++){
            diff = target - nums[i];
            if(map.containsKey(nums[i])){
                result[0] = map.get(nums[i]);
                result[1] = i;
            }
            map.put(diff, i);
        }
        return result;
    }
}
