class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. Create a map
        Map<Integer, Integer> map = new HashMap<>();
        
        // 2. store the num on the map
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 3. Sort the map
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a, b) -> map.get(b) - map.get(a));

        // 4. count them
        int[] result = new int[k];
        for (int i=0; i < k; i++) {
            result[i] = list.get(i);
        }
    
        // 5. return empty int array
        return result;
    }
}
