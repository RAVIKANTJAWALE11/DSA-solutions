class Solution {
    public int findGCD(int[] arr) {
        int min = 100000000;
        int max = 0;
        for(int i =0 ; i<arr.length ;i++){
            if(arr[i]>max) max = arr[i];
            if(arr[i]<min) min = arr[i];
        }
        return gcd(max , min);
        
    }
     public static int gcd(int a, int b) {

        if(a==0) return b;
        return gcd (b%a ,a);
    }

}