# LCA of three Nodes

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# LCA of three Nodes
Easy
0/40
Average time to solve is 20m
5566 upvotes
Asked in companies
## Problem statement
Send feedback

You have been given a Binary Tree of 'N' nodes where the nodes have integer values and three integers 'N1', 'N2', and 'N3'. Find the LCA(Lowest Common Ancestor) of the three nodes represented by the given three('N1', 'N2', 'N3') integer values in the Binary Tree.

 **For example:** 

```
For the given binary tree: the LCA of (7,8,10) is 1

```

 **Note:** 

```
All of the node values of the binary tree will be unique.

N1, N2, and N3  will always exist in the binary tree.

```

Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** 

```
1 <= T <= 10
1 <= N <= 10^5
0 <= node data <= 10^9
0 <= N1 <= 10^9
0 <= N2 <= 10^9
0 <= N3 <= 10^9

Time Limit: 1sec

```

 **Sample Input 1:** 

```
1
8 9 11
1 2 3 4 5 6 7 8 9 -1 -1 -1 -1 -1 -1 10 -1 11 -1 -1 -1 -1 -1

```

 **Sample Output 1:** 

```
4

```

 **Sample Input 2:** 

```
2
7 8 2
1 2 3 4 5 6 7 8 9 -1 -1 -1 -1 -1 -1 10 -1 11 -1 -1 -1 -1 -1
5 6 7
1 2 3 4 5 6 7 8 9 -1 -1 -1 -1 -1 -1 10 -1 11 -1 -1 -1 -1 -1

```

 **Sample Output 2:** 

```
1
1

```

 **Explanation to Sample Input 2:** 

```
For both inputs, the binary tree will be represented as

```

```
For the first test case, the LCA of 7,8,2 in the given tree is 2 

For the second test case. the LCA of 5,6,7 in the given tree is 1,   

```

 **Hints:** 

```
1. Think of finding LCA from the paths to all three nodes.

```

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T07:20:02.488Z  

```py
import queue

class BinaryTreeNode:
    def __init__(self, data):
        self.data = data
        self.left = None
        self.right = None


def lcaOfThreeNodes(root, node1, node2, node3):

    # Build parent map using iterative traversal
    parent = {root.data: None}
    stack = [root]

    while stack:
        curr = stack.pop()

        if curr.left:
            parent[curr.left.data] = curr.data
            stack.append(curr.left)

        if curr.right:
            parent[curr.right.data] = curr.data
            stack.append(curr.right)

    # Find all ancestors of node1
    ancestors = set()
    curr = node1

    while curr is not None:
        ancestors.add(curr)
        curr = parent[curr]

    # Find LCA of node1 and node2
    curr = node2

    while curr not in ancestors:
        curr = parent[curr]

    lca12 = curr

    # Find ancestors of lca12
    ancestors.clear()
    curr = lca12

    while curr is not None:
        ancestors.add(curr)
        curr = parent[curr]

    # Find LCA of lca12 and node3
    curr = node3

    while curr not in ancestors:
        curr = parent[curr]

    return curr


# Building the tree
def buildLevelTree(levelorder):

    index = 0
    length = len(levelorder)

    if length <= 0 or levelorder[0] == -1:
        return None

    root = BinaryTreeNode(levelorder[index])
    index += 1

    q = queue.Queue()
    q.put(root)

    while not q.empty() and index < length:

        currentNode = q.get()

        leftChild = levelorder[index]
        index += 1

        if leftChild != -1:
            leftNode = BinaryTreeNode(leftChild)
            currentNode.left = leftNode
            q.put(leftNode)

        if index < length:
            rightChild = levelorder[index]
            index += 1

            if rightChild != -1:
                rightNode = BinaryTreeNode(rightChild)
                currentNode.right = rightNode
                q.put(rightNode)

    return root


# Main function
t = int(input())

while t > 0:

    arr = list(map(int, input().split()))[:3]

    li = list(map(int, input().split()))

    root = buildLevelTree(li)

    print(lcaOfThreeNodes(root, arr[0], arr[1], arr[2]))

    t -= 1
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/lca-of-three-nodes_794944?interviewProblemRedirection=true&leftPanelTabValue=SUBMISSION)