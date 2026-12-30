class Solution {
    public void printTillN(int n) {
        // code here
        print(n , 1);
        
    }
     public void print(int n , int a){
         if(a>n) return;
         System.out.print(a+" ");
         print(n,a+1);
     }
}