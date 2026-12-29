class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();
        Arrays.sort(sChar);
        Arrays.sort(tChar);

        String sString = String.valueOf(sChar);
        String tString = String.valueOf(tChar);

        if (sString.equalsIgnoreCase(tString)) {
            return true;
        }

        return false;
    }
}
