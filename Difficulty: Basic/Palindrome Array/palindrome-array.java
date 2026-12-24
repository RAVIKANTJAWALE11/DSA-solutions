class Solution {
    public static boolean isPalindrome(int[] arr) {
        // code here
        return valid(arr , 0 , arr.length-1);
    }
     public static boolean valid(int[] arr , int i , int j ){
         if(i>=j) return true ;
         if(arr[i]!=arr[j]) return false ;
         return valid(arr , i+1 , j-1);
     }
}

