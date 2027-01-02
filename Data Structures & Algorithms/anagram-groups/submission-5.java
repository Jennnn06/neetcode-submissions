class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] strChar = str.toCharArray();
            Arrays.sort(strChar);

            String strCharString = String.valueOf(strChar);
            if (!map.containsKey(strCharString)) {
                map.put(strCharString, new ArrayList<>());
            }

            map.get(strCharString).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
