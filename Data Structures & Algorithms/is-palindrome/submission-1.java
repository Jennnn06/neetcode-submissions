class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();
        for (char c : s.toCharArray()) {
            if(Character.isLetterOrDigit(c)) {
                clean.append(c);
            }
        }
        
        String forward = clean.toString();
        String reverse = clean.reverse().toString();

        return forward.equalsIgnoreCase(reverse);
    }
}
