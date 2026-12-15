class Solution {
    public int maxScore(int[] arr, int k) {
        int sum = 0;
        int max = 0;
        int n = arr.length;
        int j = n-1;
        for(int i = 0;i<k;i++){
            sum +=arr[i];
        }
        max = sum ;
        int i = k-1;
        while(i>=0){
            sum += arr[j]-arr[i];
            max = Math.max(sum,max);
            j--;
            i--;
        }
        return max;
    }
}