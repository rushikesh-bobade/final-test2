# ODDSUM - Rating 1600

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Odd Sum

Given an integer $N$, consider all arrays $A$ of size $N$ such that:

- All the elements are non-negative and distinct.
- All prefix sums are odd. Formally, for all $i$ such that $1 \le i \le N$, $\sum_{j=1}^i A_j$ is odd.

Among all possible arrays $A$, output the smallest possible sum of the elements of the array.

 **Note** : Since the Input/Output may be large, it is preferred to use fast I/O.

### Input Format
- The first line contains $T$ - the number of test cases. Then the test cases follow.
- The first line of each test case contains $N$ - the size of the array.
### Output Format

For each test case, output on one line the smallest sum among all arrays satisfying the constraints.

### Constraints
- $1 \leq T \leq 10^6$
- $1 \leq N \leq 10^9$
### Sample 1:
Input
Output

```
1
3
```

```
3
```

### Explanation:
- Test case $1$: A possible array is $[1, 2, 0]$. $[1, 0, 0]$ is not valid because $0$ occurs twice in it; $[0, 1, 2]$ is not valid because the prefix sum until the first index is $0$, which is even. Another possible array is $[5, 2, 4]$. $[1, 2, 0]$ yields the sum $3$, and we can prove that there are no valid arrays that have sum less than $3$.

## Solution

**Language:** JavaScript  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:57:25.766Z  

```js

import java.io.*;

class Codechef
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0)
        {
            long n = Long.parseLong(br.readLine().trim());

            long ans = (n - 1) * (n - 2) + 1;

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/ODDSUM)