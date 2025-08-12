package com.optichain.logistics.inventory;


public class AVLTree {

    
    private class AVLNode {
        int key;        // The product ID
        Product value;  // The Product object
        int height;
        AVLNode left;
        AVLNode right;

        AVLNode(int key, Product value) {
            this.key = key;
            this.value = value;
            this.height = 1; 
        }
    }

    private AVLNode root;


    private int height(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    private int max(int a, int b) {
        return Math.max(a, b);
    }

    private int getBalance(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    

    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

      
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        
        return x;
    }

    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

       
        y.left = x;
        x.right = T2;

      
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

       
        return y;
    }

  

    public void insert(Product product) {
        if (product == null) return;
        root = insert(root, product.getProductID(), product);
    }

    public Product find(int key) {
        AVLNode resultNode = find(root, key);
        return (resultNode != null) ? resultNode.value : null;
    }

    public void delete(int key) {
        root = deleteNode(root, key);
    }

   

    private AVLNode insert(AVLNode node, int key, Product value) {
        
        if (node == null) {
            return (new AVLNode(key, value));
        }

        if (key < node.key) {
            node.left = insert(node.left, key, value);
        } else if (key > node.key) {
            node.right = insert(node.right, key, value);
        } else {
           
            node.value = value;
            return node;
        }

        
        node.height = 1 + max(height(node.left), height(node.right));

        
        int balance = getBalance(node);

        
        if (balance > 1 && key < node.left.key) {
            return rightRotate(node);
        }

        
        if (balance < -1 && key > node.right.key) {
            return leftRotate(node);
        }

        
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

      
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

       
        return node;
    }
    
    private AVLNode find(AVLNode node, int key) {
        if (node == null || node.key == key) {
            return node;
        }
        
        if (key < node.key) {
            return find(node.left, key);
        }
        
        return find(node.right, key);
    }


    private AVLNode deleteNode(AVLNode root, int key) {
        
        if (root == null) {
            return root;
        }

        if (key < root.key) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.key) {
            root.right = deleteNode(root.right, key);
        } else {
        
            if ((root.left == null) || (root.right == null)) {
                AVLNode temp = (root.left != null) ? root.left : root.right;
              
                if (temp == null) {
                    root = null;
                } else { 
                    root = temp;
                }
            } else {
               
                AVLNode temp = minValueNode(root.right);
                
                root.key = temp.key;
                root.value = temp.value;
                
                root.right = deleteNode(root.right, temp.key);
            }
        }

        
        if (root == null) {
            return root;
        }

        
        root.height = max(height(root.left), height(root.right)) + 1;

       
        int balance = getBalance(root);

        
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

     
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
    
    /**
     * Perform inorder traversal to get all products
     */
    public java.util.List<Product> inorderTraversal() {
        java.util.List<Product> result = new java.util.ArrayList<>();
        inorderTraversal(root, result);
        return result;
    }
    
    private void inorderTraversal(AVLNode node, java.util.List<Product> result) {
        if (node != null) {
            inorderTraversal(node.left, result);
            result.add(node.value);
            inorderTraversal(node.right, result);
        }
    }
}