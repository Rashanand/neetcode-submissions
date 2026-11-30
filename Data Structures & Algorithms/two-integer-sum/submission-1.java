class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums != null) {
            Map<Integer, Integer> remainder = new HashMap<>();
            for(int i = 0; i < nums.length; i++) {
                int remains = target - nums[i];
                if(remainder.containsKey(nums[i])) {
                    return new int[]{remainder.get(nums[i]), i};
                } else {
                    remainder.put(remains, i);
                }
            }
        }
        return null;
    }
}
