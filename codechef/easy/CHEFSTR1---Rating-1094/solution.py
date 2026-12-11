
# cook your dish here

t = int(input())

for _ in range(t):
    n = int(input())
    s = list(map(int, input().split()))

    ans = 0

    for i in range(1, n):
        ans += abs(s[i] - s[i - 1]) - 1

    print(ans)
