class Solution{
    public boolean isPalindrome(String s){
        int start=0, end=s.length()-1;
        while(start<end){
            while(start<end&&!Character.isLetterOrDigit(s.charAt(start))) start++;
            while(start<end&&!Character.isLetterOrDigit(s.charAt(end)))   end--;
            if(Character.toLowerCase(s.charAt(start))!=Character.toLowerCase(s.charAt(end)))
                return false;
            start++; end--;
        }
        return true;
    }
}


// class Solution {
//     public boolean isPalindrome(String s) {
//         String n = s.toLowerCase().replaceAll("[^a-z0-9]", "");
//         String m = new StringBuilder(n).reverse().toString();
//         return n.equals(m);
//     }
// }