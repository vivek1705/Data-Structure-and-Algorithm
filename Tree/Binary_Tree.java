public class Binary_Tree {

        // Define a static inner class for nodes
        static class Node {
            int data; 
            Node left; 
            Node right; 
    
            // Constructor to initialize a node
            Node(int data) {
                this.data = data;
                this.left = null; // Initialize left child to null
                this.right = null; // Initialize right child to null
            }
        }
    
        // Define a static inner class for binary trees
        static class BinaryTree {

            static int idx = -1; // Index to track the current node in the array

            // Method to build a binary tree from an array
            public static Node buildTree(int nodes[]) {
                idx++; 
                
                // If the current node is -1, return null (indicating no child)
                if (nodes[idx] == -1) {
                    return null;
                }
                
                // Create a new node with the current data
                Node newNode = new Node(nodes[idx]);
                newNode.left = buildTree(nodes);       // Recursively build the left subtree
                newNode.right = buildTree(nodes);     // Recursively build the right subtree
                return newNode;                      // Return the new node
            }
    
            // Method for preorder traversal (root -> left -> right)
            public static void preorder(Node root) {
                if (root == null) {
                    return;
                }
            
                System.out.print(root.data + " ");
                preorder(root.left);
                preorder(root.right);
            }
    
            // Method for inorder traversal (left -> root -> right)
            public static void inorder(Node root) {
                if (root == null) {
                    return;
                }
                
                inorder(root.left);
                System.out.print(root.data + " ");
                inorder(root.right);
            }
    
            // Method for postorder traversal (left -> right -> root)
            public static void postorder(Node root) {
         
                if (root == null) {
                    return;
                }

                postorder(root.left);
                postorder(root.right);
                System.out.print(root.data + " ");
            }
        }
    
        // Main method
        public static void main(String args[]) {

            // Define an array to represent the binary tree
            int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
            
            // Build the binary tree
            Node root = BinaryTree.buildTree(nodes);
           
            System.out.println("Root Node: " + root.data);
    
            // Perform preorder traversal
            System.out.println("Preorder Traversal:");
            BinaryTree.preorder(root);
            System.out.println();
    
            // Perform inorder traversal
            System.out.println("Inorder Traversal:");
            BinaryTree.inorder(root);
            System.out.println();
    
            // Perform postorder traversal
            System.out.println("Postorder Traversal:");
            BinaryTree.postorder(root);
            System.out.println();
        }
    }