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
     * Complete the 'poisonousPlants' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY p as parameter.
     */


public static int poisonousPlants(List<Integer> p) {
    Stack<int[]> stack = new Stack<>();
    int maxDays = 0;

    for (int pesticide : p) {
        int days = 0;

        // Remove plants with pesticide >= current plant
        while (!stack.isEmpty() && stack.peek()[0] >= pesticide) {
            days = Math.max(days, stack.pop()[1]);
        }

        // If stack is empty, this plant will never die
        if (stack.isEmpty()) {
            days = 0;
        } else {
            days++;
        }

        maxDays = Math.max(maxDays, days);

        stack.push(new int[]{pesticide, days});
    }

    return maxDays;
}


}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> p = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int result = Result.poisonousPlants(p);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
