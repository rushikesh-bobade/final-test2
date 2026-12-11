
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
