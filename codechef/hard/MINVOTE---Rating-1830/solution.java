
import java.util.*;
import java.io.*;

class Codechef
{
    static int lowerBound(long[] a, int l, int r, long x) {
        while (l < r) {
            int mid = l + (r - l) / 2;

            if (a[mid] >= x)
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }

    static int upperBound(long[] a, int l, int r, long x) {
        while (l < r) {
            int mid = l + (r - l) / 2;

            if (a[mid] > x)
                r = mid;
            else
                l = mid + 1;
        }
        return l;
    }

    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long[] s = new long[n];
            long[] pref = new long[n + 1];

            for (int i = 0; i < n; i++) {
                s[i] = sc.nextLong();
                pref[i + 1] = pref[i] + s[i];
            }

            int[] diff = new int[n + 1];

            for (int i = 0; i < n; i++) {

                // Find leftmost minion who receives
                // a vote from minion i.

                int left = lowerBound(
                    pref, 1, i + 1,
                    pref[i] - s[i]
                );

                int l = left - 1;

                // Find rightmost minion who receives
                // a vote from minion i.

                int right = upperBound(
                    pref, i + 1, n,
                    pref[i + 1] + s[i]
                );

                int r = right - 1;

                // Range update for left side
                if (l <= i - 1) {
                    diff[l]++;
                    diff[i]--;
                }

                // Range update for right side
                if (i + 1 <= r) {
                    diff[i + 1]++;
                    diff[r + 1]--;
                }
            }

            int votes = 0;

            StringBuilder ans = new StringBuilder();

            for (int i = 0; i < n; i++) {
                votes += diff[i];

                if (i > 0)
                    ans.append(" ");

                ans.append(votes);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
