class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i=0; i < nums.length; i++) {
            int completence = target - nums[i];

            if (map.containsKey(completence)) {
                return new int[]{map.get(completence), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    } 
}
