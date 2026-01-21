public class BinarySearchTree {

    private Node root;

    private static class Node {
        int value;
        Node left, right;

        Node(int value) {
            this.value = value;
        }
    }

    Node insert(Node node, int value) {
        if (node == null)
            return new Node(value);

        if (value < node.value)
            node.left = insert(node.left, value);
        else
            node.right = insert(node.right, value);

        return node;
    }

    void inOrder(Node node) {
        if (node == null)
            return;

        inOrder(node.left);
        System.out.print(node.value + " ");
        inOrder(node.right);
    }

    void preOrder(Node node) {
        if (node == null)
            return;

        System.out.print(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    void postOrder(Node node) {
        if (node == null)
            return;

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value + " ");
    }

    boolean search(Node node, int key) {
        if (node == null)
            return false;

        if (node.value == key)
            return true;

        return key < node.value
                ? search(node.left, key)
                : search(node.right, key);
    }

    Node delete(Node node, int key) {
        if (node == null)
            return null;

        if (key < node.value)
            node.left = delete(node.left, key);
        else if (key > node.value)
            node.right = delete(node.right, key);
        else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;

            node.value = minValue(node.right);
            node.right = delete(node.right, node.value);
        }
        return node;
    }

    int minValue(Node node) {
        while (node.left != null)
            node = node.left;
        return node.value;
    }

    int maxValue(Node node) {
        while (node.right != null)
            node = node.right;
        return node.value;
    }

    int totalNodes(Node node) {
        if (node == null)
            return 0;

        return 1 + totalNodes(node.left) + totalNodes(node.right);
    }

    int leafNodes(Node node) {
        if (node == null)
            return 0;

        if (node.left == null && node.right == null)
            return 1;

        return leafNodes(node.left) + leafNodes(node.right);
    }

    int height(Node node) {
        if (node == null)
            return 0;

        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        int[] data = {50, 30, 70, 20, 40, 60, 80};

        for (int x : data)
            bst.root = bst.insert(bst.root, x);

        System.out.print("Inorder Traversal: ");
        bst.inOrder(bst.root);
        System.out.println();

        System.out.print("Preorder Traversal: ");
        bst.preOrder(bst.root);
        System.out.println();

        System.out.print("Postorder Traversal: ");
        bst.postOrder(bst.root);
        System.out.println();

        System.out.println("Search 60: " + bst.search(bst.root, 60));

        bst.root = bst.delete(bst.root, 80);
        System.out.println("Deleted node 80");

        System.out.println("Minimum value: " + bst.minValue(bst.root));
        System.out.println("Maximum value: " + bst.maxValue(bst.root));

        System.out.println("Total nodes: " + bst.totalNodes(bst.root));
        System.out.println("Leaf nodes: " + bst.leafNodes(bst.root));
        System.out.println("Tree height: " + bst.height(bst.root));
    }
}
