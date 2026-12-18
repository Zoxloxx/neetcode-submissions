class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] array = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
          map.put(target - nums[i], i);
        }
        System.out.println(map);
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                array[0] = i;
                array[1] = map.get(nums[i]);
                if(array[0] == array[1]){
                    continue;
                }
                break;
            }
        }
        return array;
    }
}
