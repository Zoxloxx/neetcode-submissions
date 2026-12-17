class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            if(map.get(Integer.toString(nums[i])) == null){
                map.put(Integer.toString(nums[i]), i);
            } else{
                return true;
            }
        }
        return false;
    }
}