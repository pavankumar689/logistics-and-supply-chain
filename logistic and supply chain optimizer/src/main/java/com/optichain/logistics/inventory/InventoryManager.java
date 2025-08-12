package com.optichain.logistics.inventory;

public class InventoryManager {

    private final HashTable productHashTable;
    private final AVLTree productAvlTRee;

    
    public InventoryManager(int initialCapacity) {
        this.productHashTable = new HashTable(initialCapacity);
        this.productAvlTRee = new AVLTree();
    }

   
    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Cannot add a null product.");
            return;
        }
        productHashTable.put(product.getProductID(), product);
        productAvlTRee.insert(product);
    }

  
    public Product getProduct(int productID) {
        return productHashTable.get(productID);
    }
    
  
    public void updateProductQuantity(int productID, int newQuantity) {
        Product productToUpdate = productHashTable.get(productID);
        if (productToUpdate != null) {
            productToUpdate.setQuantity(newQuantity);
        } else {
            System.out.println("Update failed: Product with ID " + productID + " not found.");
        }
    }

    
    public boolean removeProduct(int productID) {
        Product removedProduct = productHashTable.remove(productID);

        if (removedProduct != null) {
            productAvlTRee.delete(productID);
            return true;
        } else {
            System.out.println("Removal failed: Product with ID " + productID + " not found.");
            return false;
        }
    }
    
  
    public Product findProductInAvl(int productID) {
        return productAvlTRee.find(productID);
    }
    
    /**
     * Get the total number of products in inventory
     */
    public int getProductCount() {
        return productHashTable.size();
    }
    
    /**
     * Get all products as a list
     */
    public java.util.List<Product> getAllProducts() {
        return productAvlTRee.inorderTraversal();
    }
}