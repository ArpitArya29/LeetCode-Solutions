1class Solution {
2    public int firstMatchingIndex(String s) {
3
4        int len = s.length();
5
6        for(int i=0; i<=len/2; i++) {
7            if(s.charAt(i) == s.charAt(len-i-1)) return i;
8        }
9
10        return -1;
11    }
12}