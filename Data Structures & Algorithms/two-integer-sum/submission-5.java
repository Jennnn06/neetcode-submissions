class Solution {
    public int[] twoSum(int[] nums, int target) {
        // 1. create a Map
        Map<Integer, Integer> map = new HashMap<>();

        // 2. create a loop that finds the complement
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int comple = target - nums[i];
            if (map.containsKey(comple)) {
                return new int[]{map.get(comple), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}
