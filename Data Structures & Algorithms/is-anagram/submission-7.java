class Solution {
    public boolean isAnagram(String s, String t) {
        // 1. Create a char array for string sorting
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        // 2. Sort the char array alphabetically
        Arrays.sort(sChar);
        Arrays.sort(tChar);

        // 3. Convert the char array back to String
        String sCharString = String.valueOf(sChar);
        String tCharString = String.valueOf(tChar);

        // 4. Compare if it equals
        if (sCharString.equalsIgnoreCase(tCharString)) {
            return true;
        }

        // 5. Default return false
        return false;
    }
}
