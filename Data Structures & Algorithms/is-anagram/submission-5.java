class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        Arrays.sort(sChar);
        Arrays.sort(tChar);

        String sCharStr = String.valueOf(sChar);
        String tCharStr = String.valueOf(tChar);

        if (sCharStr.equalsIgnoreCase(tCharStr)) {
            return true;
        }

        return false;
    }
}
