/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 class Solution {
    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {
        int size = getLength(head);
        this.current = head;
        return buildBST(size);
    }

    private int getLength(ListNode head) {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }

    private TreeNode buildBST(int count) {
        if (count <= 0) {
            return null;
        }

        // Build left subtree first using the first half of the remaining nodes
        TreeNode left = buildBST(count / 2);

        // Current linked list node is the root of this subtree
        TreeNode root = new TreeNode(current.val);
        current = current.next;

        // Build right subtree with the remaining nodes after the root
        TreeNode right = buildBST(count - (count / 2) - 1);

        root.left = left;
        root.right = right;
        return root;
    }
}