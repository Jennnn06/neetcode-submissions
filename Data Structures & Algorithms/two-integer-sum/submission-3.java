class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hash = new HashMap<>();

        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int diff = target - nums[i];

            // Return when found
            if (hash.containsKey(diff)){
                return new int[]{hash.get(diff), i};
            }
            
            // If not, add it to hash map
            hash.put(nums[i], i);
        }
        return new int[]{};
    }
}
