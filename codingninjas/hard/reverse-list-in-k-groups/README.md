# Reverse List In K Groups

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

# Reverse List In K Groups
Hard
0/120
Average time to solve is 15m
Contributed by
Vishal
426 upvotes
Asked in companies
## Problem statement
Send feedback

You are given a linked list of  ***'n'**  *nodes and an integer  ***'k'***, where 'k' is less than or equal to 'n'.

Your task is to reverse the order of each group of 'k' consecutive nodes, if 'n' is not divisible by 'k', then the last group of nodes should remain unchanged.

For example, if the linked list is 1->2->3->4->5, and 'k' is 3, we have to reverse the first three elements, and leave the last two elements unchanged. Thus, the final linked list being 3->2->1->4->5.

Implement a function that performs this reversal, and returns the head of the modified linked list.

 **Example:** 

```
Input: 'list' = [1, 2, 3, 4], 'k' = 2

Output: 2 1 4 3

Explanation:
We have to reverse the given list 'k' at a time, which is 2 in this case. So we reverse the first 2 elements then the next 2 elements, giving us 2->1->4->3.

```

 **Note:** 

```
All the node values will be distinct.

```

Detailed explanation (Input/output format, Notes, Images)
 **Sample Input 1:** 

```
6
5 4 3 7 9 2
4 

```

 **Sample Output 1:** 

```
7 3 4 5 9 2

```

 **Explanation of the Sample Input 1:** 

```
For the given test case, we reverse the nodes in groups of four. But for the last 2 elements, we cannot form a group of four, so leave them as they are. The linked list becomes 7->3->4->5->9->2. Hence the output is 7 3 4 5 9 2

```

 **Sample Input 2:** 

```
4
4 3 2 8
4 

```

 **Sample Output 2:** 

```
8 2 3 4

```

 **Expected Time Complexity:** 

```
Try to solve this in O(n). 

```

 **Expected Space Complexity:** 

```
Try to solve this using O(1) extra space.    

```

 **Constraints:** 

```
1 <= n <= 10^4
1 <= k <= n

Time Limit: 1 sec

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T07:17:14.971Z  

```cpp
/**
 * Definition for singly-linked list.
 * class Node {
 * public:
 *     int data;
 *     Node *next;
 *     Node() : data(0), next(nullptr) {}
 *     Node(int x) : data(x), next(nullptr) {}
 *     Node(int x, Node *next) : data(x), next(next) {}
 * };
 */


Node* kReverse(Node* head, int k) {
    if (head == NULL || k <= 1)
        return head;

    Node* curr = head;
    Node* prevGroup = NULL;

    while (curr != NULL) {

        // Check whether k nodes are available
        Node* temp = curr;
        int count = 0;

        while (temp != NULL && count < k) {
            temp = temp->next;
            count++;
        }

        // If fewer than k nodes remain, leave them unchanged
        if (count < k)
            break;

        Node* groupHead = curr;
        Node* prev = NULL;
        Node* next = NULL;

        // Reverse k nodes
        count = 0;

        while (curr != NULL && count < k) {
            next = curr->next;
            curr->next = prev;
            prev = curr;
            curr = next;
            count++;
        }

        // Connect the previous group
        if (prevGroup == NULL) {
            head = prev;
        } else {
            prevGroup->next = prev;
        }

        // Connect the reversed group to the next group
        groupHead->next = curr;

        // Update previous group tail
        prevGroup = groupHead;
    }

    return head;
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/reverse-list-in-k-groups_983644?interviewProblemRedirection=true&difficulty%5B%5D=Hard&leftPanelTabValue=SUBMISSION)