
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0)
        {
            long n = Long.parseLong(br.readLine().trim());

            long ans = (n - 1) * (n - 2) + 1;

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }
}
