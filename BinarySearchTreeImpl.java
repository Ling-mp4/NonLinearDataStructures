package assignment;

import java.util.LinkedList;

public class BinarySearchTreeImpl<T> {
    protected static class Node<T> {
        public Node(int key, T value) {
            this.key = key;
            this.value = value;
        }
        public int key;
        public T value;
        public Node<T> parent = null;
        public Node<T> left = null;
        public Node<T> right = null;
    }
    protected Node<T> root = null;

    protected void insert(Node<T> x, int key, T value) {
        // TODO: Task 3-A

        if (root == null) {                                                                                             // If the root is null, the tree is empty
            root = new Node<>(key,value);                                                                               // So a new node is created and set as the root
            return;                                                                                                     // Since node is already inserted, return from the function
        }

        if (key == x.key) {                                                                                             // Since trees cannot have duplicates
            x.value = value;                                                                                            // The value is replaced
        }
        else if (key < x.key) {                                                                                         // Moves down the left side of the tree
            if (x.left == null) {                                                                                       // If the key is less than the current tree
                x.left = new Node<>(key, value);                                                                        // Insert if there is no more nodes left
                x.left.parent = x;                                                                                      // And assign the parent to the node
            }
            else {
                insert(x.left, key, value);                                                                             // Recursive call to repeat the process to
            }                                                                                                           // move down left or right subtree
        }
        else {                                                                                                          // Same as the left side, but if the node is moved
            if (x.right == null) {                                                                                      // down the right side of the subtree
                x.right = new Node<>(key,value);
                x.right.parent = x;
            }
            else {
                insert(x.right, key, value);
            }
        }

    }


    protected LinkedList<T> inorderTreeWalk(Node<T> x)
    {
        // TODO: Task 3-B
        LinkedList<T> list = new LinkedList<>();                                                                        // Create a list which will hold the order of the tree walk

        if (x != null) {                                                                                                // If statement which tells if the pointer is at the end of the tree
            list.addAll(inorderTreeWalk(x.left));                                                                       // Will continue down to the bottom of the tree (left) until the node is null
            list.add(x.value);                                                                                          // and add the node before the null
            list.addAll(inorderTreeWalk(x.right));                                                                      // Which after it chooses the other path to traverse and add the values before the null
        }

        return list;
    }

    protected Node<T> search(Node<T> x, int key) {
        // TODO: Task 3-C

        if (x == null || key == x.key) {                                                                                // If the tree is empty or the kay matches the key in the tree
            return x;                                                                                                   // the node has gets returned
        }

        if (key < x.key) {                                                                                              // If the key is less than the key in the tree
            return search(x.left, key);                                                                                 // move down the left subtree
        }
        else {
            return search(x.right, key);                                                                                // Otherwise move down the right subtree
        }
    }

    protected int depth(Node<T> x) {
        // TODO: Task 3-D
        if (x == null){                                                                                                 // If x is null, the tree is empty, having a depth of 0
            return 0;
        }
        int left = depth(x.left);                                                                                       // Recursively call down the left side till the end and count for every layer of the tree
        int right = depth(x.right);                                                                                     // Doing the same with the right side of the tree

        if (left > right) {                                                                                             // Returning which ever side is deeper taking the current layer into account
            return left + 1;
        }
        else {
            return right + 1;
        }
    }

    protected Node<T> minimum(Node<T> x) {
        // TODO: Task 3-E
        if (x == null){                                                                                                 // If x is null, the tree is empty, having a depth of 0
            return null;
        }
        while (x.left != null) {                                                                                        // While loop to keep going down the tree on the left
            x = x.left;                                                                                                 //Until no more nodes are present
        }
        return x;                                                                                                       // Return the node at the far left side of the tree (Lowest)
    }

    protected Node<T> maximum(Node<T> x) {
        // TODO: Task 3-F
        if (x == null){                                                                                                 // If x is null, the tree is empty, having a depth of 0
            return null;
        }

        while (x.right != null){                                                                                        // Same as minimum, but going right (Higher)
            x = x.right;
        }
        return x;
    }

    protected Node<T> successor(Node<T> x)
    {
        // TODO: Task 3-G
        if (x.right != null) {                                                                                          // Check if the node has a subtree on the right,
            return minimum(x.right);                                                                                    // Finds the far left side of the right subtree
        }

        Node<T> parent = x.parent;                                                                                      // New variable which will be returned
        while (parent != null && x == parent.right) {                                                                   // while loop which finds the next largest node if
            x = parent;                                                                                                 // there is no right subtree (x.right == null)
            parent = parent.parent;
        }
        return parent;


    }

    protected Node<T> predecessor(Node<T> x)
    {
        // TODO: Task 3-H
        if (x.left != null) {                                                                                           // Same as successor, but checks for left subtree and
            return maximum(x.left);                                                                                     // finds the next smallest node on the right side of the tree
        }

        Node<T> parent = x.parent;
        while (parent != null && x == parent.left) {
            x = parent;
            parent = parent.parent;
        }
        return parent;
    }

    protected void transplant(Node<T> u, Node<T> v) {
        if (u.parent == null) {                                                                                         // If the parent of u is null, u is the root
            root = v;                                                                                                   // V becomes the new root
        }
        else {
            if (u == u.parent.left) {                                                                                   // Check to see if u is the child of the left or right subtree
                u.parent.left = v;
            }
            else {
                u.parent.right = v;
            }
        }
        if (v != null) {                                                                                                // If v is null, change its parent to
            v.parent = u.parent;                                                                                        //the parent of u
        }
    }

    protected void delete(Node<T> z)
    {
        // TODO: Task 3-I
        if (z.left == null) {                                                                                           // If z has no child to the left
            transplant(z, z.right);                                                                                     // Replace it with its right child
        }
        else if (z.right == null) {                                                                                     // Same as previous, but opposite
            transplant(z, z.left);
        }
        else {
            Node<T> y = minimum(z.right);                                                                               // If z has 2 children, find the successor
            if (y != z.right) {                                                                                         // If the successor is not the right child,
                transplant(y, y.right);                                                                                 // Transplant the right child
                y.right = z.right;                                                                                      // Connect z's right subtree to y
                y.right.parent = y;
            }
            transplant(z,y);                                                                                            // transplant z with y
            y.left = z.left;                                                                                            // and connect the z's left subtree to y
            y.left.parent = y;
        }
    }
}
