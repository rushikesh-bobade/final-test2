# FCTRL2 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Small factorials

You are asked to calculate factorials of some small positive integers.

### Input

An integer t, 1<=t<=100, denoting the number of testcases, followed by t lines, each containing a single integer n, 1 <= n <= 100

### Output

For each integer n given at input, display a line with the value of n!

 **Note:**  For larger numbers, their factorial can overflows any available numeric data type in C.

### Sample 1:
Input
Output

```
4
1
2
5
3
```

```
1
2
120
6
```

## Solution

**Language:** Go  
**Runtime:** 0.00 s  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:31:40.053Z  

```go

package main

import (
    "fmt"
    "math/big"
)

func main() {
    var t int
    fmt.Scan(&t)

    for ; t > 0; t-- {
        var n int
        fmt.Scan(&n)

        fact := big.NewInt(1)

        for i := 1; i <= n; i++ {
            fact.Mul(fact, big.NewInt(int64(i)))
        }

        fmt.Println(fact)
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FCTRL2)