
package main

import "fmt"

func main() {
    var t int
    fmt.Scan(&t)

    for ; t > 0; t-- {
        var x, y int
        fmt.Scan(&x, &y)

        if x > y {
            x, y = y, x
        }

        fmt.Println(x, y)
    }
}
