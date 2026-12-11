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
