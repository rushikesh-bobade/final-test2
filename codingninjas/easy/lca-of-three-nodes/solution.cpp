/**********************************************************
    Following is the Binary Tree Node class structure.

    template <typename T>
    class BinaryTreeNode {
    public :
	    T data;
	    BinaryTreeNode<T> *left;
	    BinaryTreeNode<T> *right;

	    BinaryTreeNode(T data) {
	        this -> data = data;
	        left = NULL;
	        right = NULL;
	    }
    };

***********************************************************/



BinaryTreeNode<int>* findLCA(BinaryTreeNode<int>* root, int a, int b) {
    if (root == NULL)
        return NULL;

    if (root->data == a || root->data == b)
        return root;

    BinaryTreeNode<int>* left = findLCA(root->left, a, b);
    BinaryTreeNode<int>* right = findLCA(root->right, a, b);

    if (left != NULL && right != NULL)
        return root;

    return (left != NULL) ? left : right;
}

BinaryTreeNode<int>* lcaOfThreeNodes(
    BinaryTreeNode<int>* root,
    int node1,
    int node2,
    int node3
) {
    BinaryTreeNode<int>* lca1 = findLCA(root, node1, node2);

    return findLCA(root, lca1->data, node3);
}