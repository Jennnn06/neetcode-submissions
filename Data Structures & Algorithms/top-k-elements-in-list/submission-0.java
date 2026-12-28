class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hash = new HashMap<>();

        // 1. put the num into hash
        for (int num : nums) {
            hash.put(num, hash.getOrDefault(num, 0) + 1);
        }

        // 2. create a unique list for sorting
        ArrayList<Integer> list = new ArrayList<>(hash.keySet());
        list.sort((a, b) -> hash.get(b) - hash.get(a));

        // 3. Grab top (k) that is needed
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] += list.get(i);
        }

        return result;
    }
}
