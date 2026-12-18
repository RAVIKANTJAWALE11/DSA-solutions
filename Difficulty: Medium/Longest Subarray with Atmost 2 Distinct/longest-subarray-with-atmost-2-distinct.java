class Solution {
    public int totalElements(int[] arr) {
        Map<Integer, Integer> mp = new HashMap<>();
        int i = 0, maxlen = 0;

        for (int j = 0; j < arr.length; j++) {
            mp.put(arr[j], mp.getOrDefault(arr[j], 0) + 1);
            while (mp.size() > 2) {
                mp.put(arr[i], mp.get(arr[i]) - 1);
                if (mp.get(arr[i]) == 0) {
                    mp.remove(arr[i]);
                }
                i++;
            }

            maxlen = Math.max(maxlen, j - i + 1);
        }

        return maxlen;
    }
}
