class Solution {
    int k = 1;
    public void printTillN(int n) {
        // code here
        if(n!=0){
            printTillN(n-1);
            System.out.print(n +" ");
        }
        return;
    }
}