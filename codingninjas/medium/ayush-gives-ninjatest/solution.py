from os import *
from sys import *
from collections import *
from math import *

def ayushGivesNinjatest(n, m, time):
    low = max(time)
    high = sum(time)

    ans = high

    while low <= high:
        mid = (low + high) // 2

        days = 1
        current_sum = 0

        for i in range(m):
            if current_sum + time[i] <= mid:
                current_sum += time[i]
            else:
                days += 1
                current_sum = time[i]

        if days <= n:
            ans = mid
            high = mid - 1
        else:
            low = mid + 1

    return ans