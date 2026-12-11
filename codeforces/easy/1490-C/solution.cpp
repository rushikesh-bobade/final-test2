
#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t;
    cin >> t;

    while (t--) {
        long long x;
        cin >> x;

        bool found = false;

        for (long long a = 1; a * a * a < x; a++) {
            long long rem = x - a * a * a;

            long long b = round(cbrt((long double)rem));

            for (long long k = max(1LL, b - 2); k <= b + 2; k++) {
                if (k * k * k == rem) {
                    found = true;
                    break;
                }
            }

            if (found) break;
        }

        cout << (found ? "YES" : "NO") << '\n';
    }

    return 0;
}
