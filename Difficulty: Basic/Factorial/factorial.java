class Solution {
    int factorial(int n) {
        // code here
        int ams = 0 ; 
        if(n==0) return 1;
        return n*factorial(n-1);
    }
}
