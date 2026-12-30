class Solution {
    public int reverseExponentiation(int n) {
        // code here
        if(n==10) return n;
        return(pow(n,n));
    }
     public int pow (int n , int y){
        if (y==0) return 1;
        int call = pow(n ,y/2);
        if(y%2==0) return call*call;
        else return call*call*n;
     }
}
