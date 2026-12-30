class Solution {
    public int[] twoSum(int[] nums, int target) {

        // 1. Create a map
        Map<Integer, Integer> map = new HashMap<>();

        // 2. Store the num in the map
        for (int i=0; i < nums.length; i++) {
            int completence = target - nums[i];

            if (map.containsKey(completence)) {
                return new int[]{map.get(completence), i};
            }

            map.put(nums[i], i);
        }

        // Return empty
        return new int[]{};
    }
}
