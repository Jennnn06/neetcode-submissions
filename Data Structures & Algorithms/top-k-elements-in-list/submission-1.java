class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. create a map like group anagrams.
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 2. sort them based on count descending if (map.contains key)
        List<Integer> list = new ArrayList(map.keySet());
        list.sort((a, b) -> map.get(b) - map.get(a));

        // 3. once sorted, count them.
        int[] result = new int[k];
        for (int i=0; i < k; i++) {
            result[i] = list.get(i);
        }

        // 4. show the top integers based on int k;
        return result;
    }
}
