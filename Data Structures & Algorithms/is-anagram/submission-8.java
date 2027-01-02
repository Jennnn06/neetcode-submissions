class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();
        Arrays.sort(sChar);
        Arrays.sort(tChar);

        String sCharString = String.valueOf(sChar);
        String tCharString = String.valueOf(tChar);

        if(sCharString.equalsIgnoreCase(tCharString)) {
            return true;
        }

        return false;
    }
}
