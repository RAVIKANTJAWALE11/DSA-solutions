class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
      ArrayList<Integer> res = new ArrayList<>();
      res.add(Min(arr, 0));
      res.add(Max(arr, 0));
      return res;
    }
    static int Max(int[] arr, int i) {
          if (i == arr.length - 1) {
              return arr[i];
          }
          int max = Max(arr, i + 1);
          return Math.max(arr[i], max);
      }
      static int Min(int[] arr, int i) {
          if (i == arr.length - 1) {
              return arr[i];
          }
          int min =Min(arr, i + 1);
          return Math.min(arr[i], min);
      }
}
