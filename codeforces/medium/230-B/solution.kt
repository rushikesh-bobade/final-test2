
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
