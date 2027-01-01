class Solution {
    public void printTillN(int n) {
        // code here
        print(n,1);
    }
    public void print(int n , int i){
        if(i>n) return ;
        System.out.print(i+" ");
        print(n,i+1);
    }
}