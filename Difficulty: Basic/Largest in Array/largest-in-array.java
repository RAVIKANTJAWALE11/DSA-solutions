class Solution {
    public static int largest(int[] arr) {
        return Max(arr, 0);
    }

     static int Max(int[] arr, int i) {
        if (i == arr.length - 1) {
            return arr[i];
        }
        int max = Max(arr, i + 1);
        return Math.max(arr[i], max);
    }
}
