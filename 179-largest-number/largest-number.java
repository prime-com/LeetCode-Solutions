class Solution {
    public String largestNumber(int[] s) {
 String[] arr = new String[s.length];
    for (int i = 0; i < s.length; i++)
    arr[i] = String.valueOf(s[i]);

    Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));

    if (arr[0].equals("0")) return "0";

    StringBuilder sb = new StringBuilder();
    for (String x : arr) sb.append(x);
    return sb.toString();    
    }
}