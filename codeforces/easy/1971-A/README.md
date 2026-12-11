# My First Sorting Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) ![Rating](https://img.shields.io/badge/Rating-*800-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%20944%20(Div.%204)-orange)

## Problem

A. My First Sorting Problem
time limit per test1 second
memory limit per test256 megabytes

You are given two integers $$$x$$$ and $$$y$$$.

Output two integers: the minimum of $$$x$$$ and $$$y$$$, followed by the maximum of $$$x$$$ and $$$y$$$.

Input

The first line contains a single integer $$$t$$$ ($$$1 \leq t \leq 100$$$) — the number of test cases.

The only line of each test case contains two space-separated integers $$$x$$$ and $$$y$$$ ($$$0 \leq x, y \leq 9$$$).

Output

For each test case, output two integers: the minimum of $$$x$$$ and $$$y$$$, followed by the maximum of $$$x$$$ and $$$y$$$.

Example
input

```
101 98 41 43 42 02 46 93 30 09 9
```

output

```
1 9
4 8
1 4
3 4
0 2
2 4
6 9
3 3
0 0
9 9

```

## Solution

**Language:** C++  
**Runtime:** 0 ms  
**Memory:** 0 KB  
**Submitted:** 2026-12-11T07:51:21.491Z  

```cpp

#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t;
    cin >> t;

    while (t--) {
        int x, y;
        cin >> x >> y;

        cout << min(x, y) << " " << max(x, y) << "\n";
    }

    return 0;
}

```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)