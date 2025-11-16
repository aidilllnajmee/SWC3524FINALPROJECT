// A simple, self-contained implementation of a Splay Tree in Java.

public class SimpleSplayTree {

    // Node class represents a single node in the tree
    private class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public SimpleSplayTree() {
        this.root = null;
    }

    // --- Core Splay Tree Operations ---

    // Right rotation (moves a node down and to the right)
    private Node rightRotate(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;
        return x;
    }

    // Left rotation (moves a node down and to the left)
    private Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    /**
     * The main splay operation.
     * Brings the node with the given key to the root of the tree.
     * If the key is not in the tree, the last accessed node is brought to the root.
     */
    private Node splay(Node root, int key) {
        // Base case: if root is null or the key is already at the root
        if (root == null || root.key == key) {
            return root;
        }

        // Key is in the left subtree
        if (key < root.key) {
            if (root.left == null) return root; // Key not in tree

            // Zig-Zig (left-left)
            if (key < root.left.key) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root); // First rotation
            }
            // Zig-Zag (left-right)
            else if (key > root.left.key) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null) {
                    root.left = leftRotate(root.left);
                }
            }
            // Do the second rotation for zig-zig or zig-zag
            return (root.left == null) ? root : rightRotate(root);
        }
        // Key is in the right subtree
        else {
            if (root.right == null) return root; // Key not in tree

            // Zig-Zag (right-left)
            if (key < root.right.key) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null) {
                    root.right = rightRotate(root.right);
                }
            }
            // Zig-Zig (right-right)
            else if (key > root.right.key) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root); // First rotation
            }
            // Do the second rotation for zig-zig or zig-zag
            return (root.right == null) ? root : leftRotate(root);
        }
    }

    /**
     * Inserts a key into the splay tree.
     * The newly inserted node becomes the new root.
     */
    public void insert(int key) {
        if (root == null) {
            root = new Node(key);
            return;
        }

        // Splay the tree around the key
        root = splay(root, key);

        // If key is already present, do nothing
        if (root.key == key) {
            return;
        }

        Node newNode = new Node(key);

        // Insert the new node at the root
        if (key < root.key) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }
        root = newNode;
    }

    /**
     * Searches for a key in the splay tree.
     * If found, the node with the key becomes the new root.
     * @return true if the key is found, false otherwise.
     */
    public boolean search(int key) {
        root = splay(root, key);
        // After splaying, the key will be at the root if it exists
        return (root != null && root.key == key);
    }
    
    /**
     * Deletes a key from the splay tree.
     */
    public void delete(int key) {
        if (root == null) return;
        
        // Splay the key to the root
        root = splay(root, key);
        
        // If the key is not at the root, it's not in the tree
        if (key != root.key) {
            return; 
        }
        
        // If the key is at the root, we need to join the two subtrees
        Node leftSubtree = root.left;
        Node rightSubtree = root.right;
        
        if (leftSubtree == null) {
            root = rightSubtree;
        } else {
            // Splay the largest element in the left subtree to its root
            leftSubtree = splay(leftSubtree, key);
            // Attach the right subtree to the new root of the left subtree
            leftSubtree.right = rightSubtree;
            root = leftSubtree;
        }
    }


    /**
     * Prints the key of the root node.
     */
    public void printRoot() {
        if (root != null) {
            System.out.println("Current Root: " + root.key);
        } else {
            System.out.println("Tree is empty.");
        }
    }

    // --- Main Method for Demonstration ---
    public static void main(String[] args) {
        SimpleSplayTree tree = new SimpleSplayTree();

        System.out.println("--- Inserting nodes into the Splay Tree ---");
        tree.insert(50);
        tree.printRoot(); // Root should be 50
        tree.insert(30);
        tree.printRoot(); // Root should be 30
        tree.insert(70);
        tree.printRoot(); // Root should be 70
        tree.insert(20);
        tree.printRoot(); // Root should be 20

        System.out.println("\n--- Searching for a node ---");
        System.out.println("Searching for 50...");
        tree.search(50);
        tree.printRoot(); // Now, 50 should become the root

        System.out.println("\n--- Searching for another node ---");
        System.out.println("Searching for 30...");
        tree.search(30);
        tree.printRoot(); // Now, 30 should become the root

        System.out.println("\n--- Deleting a node ---");
        System.out.println("Deleting 30 (which is the current root)...");
        tree.delete(30);
        // The new root will be the largest element in the left subtree (20)
        tree.printRoot();
    }
}