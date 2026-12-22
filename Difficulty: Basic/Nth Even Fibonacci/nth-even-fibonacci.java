class Solution {
    static int nthEvenFibonacci(int n) {
        if (n == 0) return 0;

        int num = n * 3;
        int a = 0, b = 1;

        for (int i = 2; i <= num; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }
}