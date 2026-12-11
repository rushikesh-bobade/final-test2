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

**Language:** JavaScript  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T07:15:38.668Z  

```js
function lcaOfThreeNodes(parent, depth, n1, n2, n3) {
    // Store all ancestors of node1
    let ancestors = new Set();

    let curr = n1;

    while (curr !== null) {
        ancestors.add(curr);
        curr = parent.get(curr);
    }

    // Find LCA of node1 and node2
    curr = n2;

    while (!ancestors.has(curr)) {
        curr = parent.get(curr);
    }

    let lca12 = curr;

    // Store ancestors of lca12
    ancestors.clear();

    curr = lca12;

    while (curr !== null) {
        ancestors.add(curr);
        curr = parent.get(curr);
    }

    // Find LCA of lca12 and node3
    curr = n3;

    while (!ancestors.has(curr)) {
        curr = parent.get(curr);
    }

    return curr;
}

process.stdin.resume();
process.stdin.setEncoding('ascii');

var input_stdin = "";
var input_stdin_array = "";
var input_currentline = 0;

process.stdin.on('data', function (data) {
    input_stdin += data;
});

process.stdin.on('end', function () {
    input_stdin_array = input_stdin.trim().split("\n");
    main();
});

function readLine() {
    return input_stdin_array[input_currentline++];
}

function main() {
    let t = parseInt(readLine().trim());
    let output = [];

    while (t--) {
        let targets = readLine().trim().split(/\s+/).map(Number);

        let n1 = targets[0];
        let n2 = targets[1];
        let n3 = targets[2];

        let arr = readLine().trim().split(/\s+/).map(Number);

        let parent = new Map();
        let depth = new Map();

        let queue = [];
        let idx = 0;

        let root = arr[0];

        queue.push(root);
        parent.set(root, null);
        depth.set(root, 0);

        let pos = 1;

        while (idx < queue.length && pos < arr.length) {
            let node = queue[idx++];

            // Left child
            if (pos < arr.length && arr[pos] !== -1) {
                let left = arr[pos];

                parent.set(left, node);
                depth.set(left, depth.get(node) + 1);
                queue.push(left);
            }
            pos++;

            // Right child
            if (pos < arr.length && arr[pos] !== -1) {
                let right = arr[pos];

                parent.set(right, node);
                depth.set(right, depth.get(node) + 1);
                queue.push(right);
            }
            pos++;
        }

        let ans = lcaOfThreeNodes(
            parent, depth, n1, n2, n3
        );

        output.push(ans);
    }

    console.log(output.join('\n'));
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/lca-of-three-nodes_794944?interviewProblemRedirection=true&leftPanelTabValue=SUBMISSION)