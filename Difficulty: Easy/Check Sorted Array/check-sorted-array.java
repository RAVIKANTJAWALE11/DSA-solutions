class Solution {
    public boolean isSorted(int[] arr) {
        return sort(arr, 0, 1);
    }

    public boolean sort(int[] arr, int i, int j) {
        if (j >= arr.length) {
            return true;
        }
        if (arr[i] > arr[j]) {
            return false;
        }
        return sort(arr, i + 1, j + 1);
    }
}