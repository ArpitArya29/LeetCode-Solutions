1class Solution {
2
3    private int fibo(int[] dpArr, int t) {
4        if(t == 0 || t == 1) return t;
5
6        if(dpArr[t]  != 0) return dpArr[t];
7
8        return dpArr[t] = fibo(dpArr, t-1) + fibo(dpArr, t-2);
9    }
10
11    public int fib(int n) {
12        int[] arr = new int[n+1];
13
14        return fibo(arr, n);
15    }
16}