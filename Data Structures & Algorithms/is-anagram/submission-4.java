class Solution {
    public boolean isAnagram(String s, String t) {
        // 1. Convert the string to character array
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        // 2. sort
        Arrays.sort(sChar);
        Arrays.sort(tChar);

        // 3. condition
        String sCharString = String.valueOf(sChar);
        String tCharString = String.valueOf(tChar);

        if (sCharString.equals(tCharString)) {
            return true;
        }

        // 4. return false
        return false;
    }
}
