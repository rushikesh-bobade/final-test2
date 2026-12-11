# LCA of three Nodes

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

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

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T07:20:46.777Z  

```java
/**********************************************************
	Following is the Binary Tree Node class.

	class BinaryTreeNode<T> {
	    T data;
	    BinaryTreeNode<T> left;
	    BinaryTreeNode<T> right;

	    public BinaryTreeNode(T data) {
		this.data = data;
	    }
	}
	
***********************************************************/


public class Solution {

    public static BinaryTreeNode<Integer> findLCA(
            BinaryTreeNode<Integer> root, int a, int b) {

        if (root == null)
            return null;

        if (root.data == a || root.data == b)
            return root;

        BinaryTreeNode<Integer> left = findLCA(root.left, a, b);
        BinaryTreeNode<Integer> right = findLCA(root.right, a, b);

        if (left != null && right != null)
            return root;

        return (left != null) ? left : right;
    }

    public static BinaryTreeNode<Integer> lcaOfThreeNodes(
            BinaryTreeNode<Integer> root,
            int node1,
            int node2,
            int node3) {

        BinaryTreeNode<Integer> lca1 = findLCA(root, node1, node2);

        return findLCA(root, lca1.data, node3);
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/lca-of-three-nodes_794944?interviewProblemRedirection=true&leftPanelTabValue=SUBMISSION)