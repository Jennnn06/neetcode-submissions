class Solution {
    public boolean hasDuplicate(int[] nums) {
        // 1. create a set
        Set<Integer> set = new HashSet<>();

        // 2. create a for loop to check the inside of nums
        for (int num : nums) {
            
            // 2a.  return true if that appears already
            if (set.contains(num)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }
}