class Solution {
    public ArrayList<Integer> findIndex(int[] arr, int key) {
        ArrayList<Integer> res = new ArrayList<>();
        res.add(-1); // first index
        res.add(-1); // last index
        fun(arr, key, res, 0);
        return res;
    }

    public static void fun(int[] arr, int key, ArrayList<Integer> res, int i) {
        if (i >= arr.length) return;

        if (arr[i] == key) {
            if (res.get(0) == -1) {
                res.set(0, i); 
            }
            res.set(1, i);    
        }

        fun(arr, key, res, i + 1);
    }
}