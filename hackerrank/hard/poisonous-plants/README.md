# Poisonous Plants

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

There are a number of plants in a garden. Each of the plants has been treated with some amount of pesticide. After each day, if any plant has more pesticide than the plant on its left, being weaker than the left one, it dies.  
  
You are given the initial values of the pesticide in each of the plants. Determine the number of days after which no plant dies, i.e. the time after which there is no plant with more pesticide content than the plant to its left.  
  
**Example**  

$p = [3,6,2,7,5]$  // pesticide levels

Use a $1$-indexed array.  On day $1$, plants $2$ and $4$ die leaving $p' = [3,2,5]$.  On day $2$, plant $3$ in $p'$ dies leaving $p'' = [3,2]$.  There is no plant with a higher concentration of pesticide than the one to its left, so plants stop dying after day $2$.  

**Function Description**  
Complete the function *poisonousPlants* in the editor below.  

poisonousPlants has the following parameter(s):

- *int p[n]*: the pesticide levels in each plant  

Returns  
- *int*: the number of days until plants no longer die from pesticide  

**Input Format**

The first line contains an integer $n$, the size of the array $p$.  
The next line contains $n$ space-separated integers $p[i]$.  


**Constraints**

$1 \le n \le 10^5$  
$0 \le p[i] \le 10^9$

**Output Format**

## Solution

**Language:** Kotlin  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:27:40.379Z  

```kt
import java.io.*
import java.math.*
import java.security.*
import java.text.*
import java.util.*
import java.util.concurrent.*
import java.util.function.*
import java.util.regex.*
import java.util.stream.*
import kotlin.collections.*
import kotlin.comparisons.*
import kotlin.io.*
import kotlin.jvm.*
import kotlin.jvm.functions.*
import kotlin.jvm.internal.*
import kotlin.ranges.*
import kotlin.sequences.*
import kotlin.text.*

/*
 * Complete the 'poisonousPlants' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts INTEGER_ARRAY p as parameter.
 */


fun poisonousPlants(p: Array<Int>): Int {
    val stack = Stack<Pair<Int, Int>>()
    var maxDays = 0

    for (pesticide in p) {
        var days = 0

        while (stack.isNotEmpty() && stack.peek().first >= pesticide) {
            days = maxOf(days, stack.pop().second)
        }

        if (stack.isEmpty()) {
            days = 0
        } else {
            days++
        }

        maxDays = maxOf(maxDays, days)

        stack.push(Pair(pesticide, days))
    }

    return maxDays
}


fun main(args: Array<String>) {
    val n = readLine()!!.trim().toInt()

    val p = readLine()!!.trimEnd().split(" ").map{ it.toInt() }.toTypedArray()

    val result = poisonousPlants(p)

    println(result)
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/poisonous-plants/problem)