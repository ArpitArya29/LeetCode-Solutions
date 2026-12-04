# 3884. First Matching Character From Both Ends

## Problem Overview

You are given a string s of length n consisting of lowercase English letters. Return the smallest index i such that s[i] == s[n - i - 1].

## Examples

### Example 1

**Input:**
```text
s = "abcacbd"
```

**Output:**
```text
1
```

**Explanation:**

At index i = 1, s[1] and s[5] are both 'b'.

No smaller index satisfies the condition, so the answer is 1.

### Example 2

**Input:**
```text
s = "abc"
```

**Output:**
```text
1
```

**Explanation:**

​​​​​​​At index i = 1, the two compared positions coincide, so both characters are 'b'.

No smaller index satisfies the condition, so the answer is 1.

### Example 3

**Input:**
```text
s = "abcdab"
```

**Output:**
```text
-1
```

**Explanation:**

​​​​​​​For every index i, the characters at positions i and n - i - 1 are different.

Therefore, no valid index exists, so the answer is -1.

## Solution

This directory contains my submitted solution for this problem.

- `3884. First Matching Character From Both Ends.java`

## LeetCode

[View Problem on LeetCode](https://leetcode.com/problems/first-matching-character-from-both-ends/)
