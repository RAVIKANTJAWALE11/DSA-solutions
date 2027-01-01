class Solution {
    public void arrayTraversal(int[] arr) {
        // code here
        trv(arr ,0);
    }
    public void trv(int[] arr , int i){
        if(i==arr.length) return ;
        System.out.print(arr[i]+" ");
        trv(arr,i+1);
    }
}
