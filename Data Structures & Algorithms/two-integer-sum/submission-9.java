class Solution {
    public int[] twoSum(int[] nums, int target) {
        // 1. Create Map for storing every number in the nums array
        Map<Integer, Integer> map = new HashMap<>();

        // 2. Create a for loop that adds the number
        for (int i=0; i < nums.length; i++) {

            // 2a. this should be nums[i] + nums [j], but we get j as completence for O(n) 
            int completence = target - nums[i];

            if (map.containsKey(completence)) {
                return new int[]{map.get(completence), i};
            }

            map.put(nums[i], i);
        }

        // Return new integer without anything
        return new int[]{};
    }
}
