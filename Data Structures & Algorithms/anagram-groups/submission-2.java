class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] strChar = str.toCharArray();
            Arrays.sort(strChar);

            String strCharValue = String.valueOf(strChar);
            if (!map.containsKey(strCharValue)) {
                map.put(strCharValue, new ArrayList());
            }

            map.get(strCharValue).add(str);
        }

        return new ArrayList<>(map.values()); 
    }
}
