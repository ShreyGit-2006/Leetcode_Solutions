class Solution {
    TreeNode prev = null;
    TreeNode head = null;

    private void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);

        if (head == null)
            head = root;
        else
            prev.right = root;

        root.left = null;
        prev = root;

        inorder(root.right);
    }

    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        return head;
    }
}
