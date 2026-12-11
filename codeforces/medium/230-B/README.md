# T-primes

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow) ![Rating](https://img.shields.io/badge/Rating-*1300-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%20142%20(Div.%202)-orange)

## Problem

B. T-primes
time limit per test2 seconds
memory limit per test256 megabytes

We know that prime numbers are positive integers that have exactly two distinct positive divisors. Similarly, we'll call a positive integer  *t*  Т-prime, if  *t*  has exactly three distinct positive divisors.

You are given an array of  *n*  positive integers. For each of them determine whether it is Т-prime or not.

Input

The first line contains a single positive integer,  *n*  (1 ≤  *n*  ≤ 105), showing how many numbers are in the array. The next line contains  *n*  space-separated integers  *x **i*  (1 ≤  *x** i*  ≤ 1012).

Please, do not use the %lld specifier to read or write 64-bit integers in С++. It is advised to use the cin, cout streams or the %I64d specifier.

Output

Print  *n*  lines: the  *i* -th line should contain "YES" (without the quotes), if number  *x**i*  is Т-prime, and "NO" (without the quotes), if it isn't.

Examples
input

```
3
4 5 6

```

output

```
YES
NO
NO

```

Note

The given test has three numbers. The first number 4 has exactly three divisors — 1, 2 and 4, thus the answer for this number is "YES". The second number 5 has two divisors (1 and 5), and the third number 6 has four divisors (1, 2, 3, 6), hence the answer for them is "NO".

## Solution

**Language:** Kotlin  
**Runtime:** 0 ms  
**Memory:** 0 KB  
**Submitted:** 2026-12-11T08:03:46.589Z  

```kt

import kotlin.math.sqrt

fun isPrime(n: Long): Boolean {
    if (n < 2) return false

    var i = 2L

    while (i * i <= n) {
        if (n % i == 0L) return false
        i++
    }

    return true
}

fun main() {
    val n = readLine()!!.trim().toInt()

    val arr = readLine()!!.trim().split(Regex("\\s+"))

    val result = StringBuilder()

    for (s in arr) {
        val x = s.toLong()

        val root = sqrt(x.toDouble()).toLong()

        if (root * root == x && isPrime(root)) {
            result.append("YES\n")
        } else {
            result.append("NO\n")
        }
    }

    print(result)
}

```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)