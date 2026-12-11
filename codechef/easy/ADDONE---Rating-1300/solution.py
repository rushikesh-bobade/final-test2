
# cook your dish here

t = int(input())

for _ in range(t):
    n = list(input().strip())

    i = len(n) - 1

    while i >= 0 and n[i] == '9':
        n[i] = '0'
        i -= 1

    if i == -1:
        n.insert(0, '1')
    else:
        n[i] = chr(ord(n[i]) + 1)

    print(''.join(n))
