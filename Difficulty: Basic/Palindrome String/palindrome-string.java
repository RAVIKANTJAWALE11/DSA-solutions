class Solution {
    public boolean palindrome(String s,int i,int j){
           if(i>=j) return true;
           if (s.charAt(i) < 48 || (s.charAt(i) > 57 && s.charAt(i) < 65) || (s.charAt(i) > 90 && s.charAt(i) < 97) || s.charAt(i) > 122) {
               return palindrome(s, i + 1, j);
           }
           if (s.charAt(j) < 48 || (s.charAt(j) > 57 && s.charAt(j) < 65) || (s.charAt(j) > 90 && s.charAt(j) < 97) || s.charAt(j) > 122) {
               return palindrome(s, i, j - 1);
           }
           char ch = Character.toLowerCase(s.charAt(i));
           char ch2 = Character.toLowerCase(s.charAt(j));



           if(ch == ch2) return palindrome(s,i+1,j-1);
           else return false;
       }
    boolean isPalindrome(String s) {
        // code here
        int n  = s.length();
               if(n==1 || n==0) return true;
               return palindrome(s,0,n-1);
    }
}