class Solution {
  public void reverseArray(int arr[]) {
    // code here
    rev(arr, 0, arr.length - 1);
  }
  public void rev(int arr[], int i, int j) {
    if (i >= j)
      return;
    int z = arr[i];
    arr[i] = arr[j];
    arr[j] = z;
    rev(arr,i+1,j-1);
  }
}