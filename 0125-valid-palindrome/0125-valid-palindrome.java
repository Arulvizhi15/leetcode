class Solution {
    public boolean isPalindrome(String s) {
        String n = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        String m = new StringBuilder(n).reverse().toString();
        return n.equals(m);
    }
}