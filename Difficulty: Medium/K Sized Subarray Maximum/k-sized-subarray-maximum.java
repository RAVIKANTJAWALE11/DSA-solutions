class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
        int n = arr.length;

        ArrayList<Integer> ans = new ArrayList<>();
        Deque<Integer> dq = new LinkedList<>();

        for(int i=0;i<k-1;i++){
            while( !dq.isEmpty() && arr[dq.peekLast()] <= arr[i] ) dq.pollLast();

            dq.addLast(i);
        }

        for(int i=k-1;i<n;i++){
            while( !dq.isEmpty() && arr[dq.peekLast()] <= arr[i] ) dq.pollLast();

            dq.addLast(i);
            if(i-dq.peekFirst() >= k) dq.pollFirst();

            ans.add(arr[dq.peekFirst()]);
        }

        return ans;
    }
}