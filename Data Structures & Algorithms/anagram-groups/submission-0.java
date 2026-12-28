class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hash = new HashMap<>();

        for (String str : strs) {
            char[] sChar = str.toCharArray();
            Arrays.sort(sChar);
            
            String charToStr = String.valueOf(sChar);
            if (!hash.containsKey(charToStr)) {
                hash.put(charToStr, new ArrayList<>());
            }

            hash.get(charToStr).add(str);
        }

        return new ArrayList<>(hash.values());
    }
}
