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