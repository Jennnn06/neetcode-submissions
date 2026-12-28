class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hash = new HashMap<>();

        for (String str : strs) {
            // 1. convert sa char
            char[] strChar = str.toCharArray();

            // 2. sort
            Arrays.sort(strChar);

            // 3. if not yet there, add it on hashmap
            String charToStr = String.valueOf(strChar);
            if (!hash.containsKey(charToStr)) {
                hash.put(charToStr, new ArrayList());
            }

            // 4. find the existing String then add the value
            hash.get(charToStr).add(str);
        }

        return new ArrayList<>(hash.values());
    }
}
