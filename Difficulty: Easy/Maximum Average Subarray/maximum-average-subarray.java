class Solution {
    public int findMaxAverage(List<Integer> arr, int k) {
        // code here
        int sum = 0 ; 
        int res = Integer.MIN_VALUE;
        int n = arr.size();
        int ind = 0;
        for(int i = 0 ; i<k ;i++){
            sum += arr.get(i);
        }
        res = sum ;
        for(int i = k ; i<n ; i++){
            sum +=arr.get(i)-arr.get(i-k);
            if(sum>res){
                res = sum ;
              ind = (i-k)+1;
            }
        }
        return ind;
    }
}