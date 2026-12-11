# GCD and MST

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red) ![Rating](https://img.shields.io/badge/Rating-*2000-blue) ![Contest](https://img.shields.io/badge/Contest-Divide%20by%20Zero%202021%20and%20Codeforces%20Round-orange)

## Problem

D. GCD and MST
time limit per test2 seconds
memory limit per test256 megabytes

You are given an array $$$a$$$ of $$$n$$$ ($$$n \geq 2$$$) positive integers and an integer $$$p$$$. Consider an undirected weighted graph of $$$n$$$ vertices numbered from $$$1$$$ to $$$n$$$ for which the edges between the vertices $$$i$$$ and $$$j$$$ ($$$i \lt j$$$) are added in the following manner:

- If $$$gcd(a_i, a_{i+1}, a_{i+2}, \dots, a_{j}) = min(a_i, a_{i+1}, a_{i+2}, \dots, a_j)$$$, then there is an edge of weight $$$min(a_i, a_{i+1}, a_{i+2}, \dots, a_j)$$$ between $$$i$$$ and $$$j$$$.
- If $$$i+1=j$$$, then there is an edge of weight $$$p$$$ between $$$i$$$ and $$$j$$$.

Here $$$gcd(x, y, \ldots)$$$ denotes the greatest common divisor (GCD) of integers $$$x$$$, $$$y$$$,....

Note that there could be multiple edges between $$$i$$$ and $$$j$$$ if both of the above conditions are true, and if both the conditions fail for $$$i$$$ and $$$j$$$, then there is no edge between these vertices.

The goal is to find the weight of the minimum spanning tree of this graph.

Input

The first line contains a single integer $$$t$$$ ($$$1 \leq t \leq 10^4$$$) — the number of test cases.

The first line of each test case contains two integers $$$n$$$ ($$$2 \leq n \leq 2 \cdot 10^5$$$) and $$$p$$$ ($$$1 \leq p \leq 10^9$$$) — the number of nodes and the parameter $$$p$$$.

The second line contains $$$n$$$ integers $$$a_1, a_2, a_3, \dots, a_n$$$ ($$$1 \leq a_i \leq 10^9$$$).

It is guaranteed that the sum of $$$n$$$ over all test cases does not exceed $$$2 \cdot 10^5$$$.

Output

Output $$$t$$$ lines. For each test case print the weight of the corresponding graph.

Example
input

```
4
2 5
10 10
2 5
3 3
4 5
5 2 4 9
8 8
5 3 3 6 10 100 9 15

```

output

```
5
3
12
46

```

Note

Here are the graphs for the four test cases of the example (the edges of a possible MST of the graphs are marked pink):

For test case 1

For test case 2

For test case 3

For test case 4

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 0 KB  
**Submitted:** 2026-12-11T07:59:00.303Z  

```java

import java.util.*;

public class Main {

    static class DSU {
        int[] parent, size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b)
                return false;

            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }

            parent[b] = a;
            size[a] += size[b];

            return true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long p = sc.nextLong();

            int[] a = new int[n];
            Integer[] indices = new Integer[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                indices[i] = i;
            }

            Arrays.sort(indices, (i, j) ->
                Integer.compare(a[i], a[j])
            );

            DSU dsu = new DSU(n);

            long ans = 0;

            for (int idx : indices) {

                if (a[idx] >= p)
                    break;

                int val = a[idx];

                // Expand towards left
                int j = idx - 1;

                while (j >= 0 && a[j] % val == 0) {

                    if (!dsu.union(j, j + 1))
                        break;

                    ans += val;
                    j--;
                }

                // Expand towards right
                j = idx + 1;

                while (j < n && a[j] % val == 0) {

                    if (!dsu.union(j - 1, j))
                        break;

                    ans += val;
                    j++;
                }
            }

            // Connect remaining components using weight p
            for (int i = 0; i < n - 1; i++) {

                if (dsu.union(i, i + 1)) {
                    ans += p;
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}

```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)