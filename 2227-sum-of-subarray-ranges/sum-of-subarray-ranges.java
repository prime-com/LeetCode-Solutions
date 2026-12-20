class Solution {
    public long subArrayRanges(int[] arr) {
     long ans = 0;   
     for ( int i = 0 ; i < arr.length ; i++ ) {

        int min = arr[i];
        int max = arr[i];

        for ( int j = i + 1 ; j < arr.length ; j++) {
            min = Math.min( min , arr[j]);
            max = Math.max( max , arr[j]);
            ans += (long) max - min;
        }
     }
     return ans;
    }
}