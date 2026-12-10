# Sherlock and Cost

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

In this challenge, you will be given an array $B$ and must determine an array $A$.  There is a special rule:  For all $i$, $A[i] \le B[i]$.  That is, $A[i]$ can be any number you choose such that $1 \le A[i] \le B[i]$.  Your task is to select a series of $A[i]$ given $B[i]$ such that the sum of the absolute difference of consecutive pairs of $A$ is maximized.  This will be the array's *cost*, and will be represented by the variable $S$ below. 

The equation can be written:

$$S = \sum_\limits{i = 2}^{N} |A[i] - A[i-1]|$$

For example, if the array $B=[1,2,3]$, we know that $1 \le A[1] \le 1$, $1 \le A[2] \le 2$, and $1 \le A[3] \le 3$.  Arrays meeting those guidelines are:
```
[1,1,1], [1,1,2], [1,1,3]
[1,2,1], [1,2,2], [1,2,3]
```
Our calculations for the arrays are as follows:
```
|1-1| + |1-1| = 0	|1-1| + |2-1| = 1	|1-1| + |3-1| = 2
|2-1| + |1-2| = 2	|2-1| + |2-2| = 1	|2-1| + |3-2| = 2
```

The maximum value obtained is $2$.

**Function Description**

Complete the *cost* function in the editor below.  It should return the maximum value that can be obtained.  

cost has the following parameter(s):  

- *B*: an array of integers  

**Input Format**

The first line contains the integer $t$, the number of test cases. 

Each of the next $t$ pairs of lines is a test case where:  
- The first line contains an integer $n$, the length of $B$  
- The next line contains $n$ space-separated integers $B[i]$  


**Constraints**

- $1 \le t \le 20$ 
- $1 \lt n \le 10^5$
- $1 \le B[i] \le 100$


**Output Format**

For each test case, print the maximum sum on a separate line.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T20:11:07.252Z  

```java
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'cost' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY B as parameter.
     */

   
public static int cost(List<Integer> B) {
    int n = B.size();

    long low = 0;
    long high = 0;

    for (int i = 1; i < n; i++) {

        long lowNew = Math.max(
            low,
            high + Math.abs(B.get(i - 1) - 1)
        );

        long highNew = Math.max(
            low + Math.abs(B.get(i) - 1),
            high + Math.abs(B.get(i) - B.get(i - 1))
        );

        low = lowNew;
        high = highNew;
    }

    return (int) Math.max(low, high);
}


}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                int n = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> B = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                    .map(Integer::parseInt)
                    .collect(toList());

                int result = Result.cost(B);

                bufferedWriter.write(String.valueOf(result));
                bufferedWriter.newLine();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/sherlock-and-cost/problem)