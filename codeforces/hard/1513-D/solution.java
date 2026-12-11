
import java.util.*;

public class Main {

    static class DSU {
        int[] parent, size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b)
                return false;

            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }

            parent[b] = a;
            size[a] += size[b];

            return true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long p = sc.nextLong();

            int[] a = new int[n];
            Integer[] indices = new Integer[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                indices[i] = i;
            }

            Arrays.sort(indices, (i, j) ->
                Integer.compare(a[i], a[j])
            );

            DSU dsu = new DSU(n);

            long ans = 0;

            for (int idx : indices) {

                if (a[idx] >= p)
                    break;

                int val = a[idx];

                // Expand towards left
                int j = idx - 1;

                while (j >= 0 && a[j] % val == 0) {

                    if (!dsu.union(j, j + 1))
                        break;

                    ans += val;
                    j--;
                }

                // Expand towards right
                j = idx + 1;

                while (j < n && a[j] % val == 0) {

                    if (!dsu.union(j - 1, j))
                        break;

                    ans += val;
                    j++;
                }
            }

            // Connect remaining components using weight p
            for (int i = 0; i < n - 1; i++) {

                if (dsu.union(i, i + 1)) {
                    ans += p;
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
