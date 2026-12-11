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