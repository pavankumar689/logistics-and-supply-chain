package com.optichain.logistics;

import com.optichain.logistics.inventory.InventoryManager;
import com.optichain.logistics.inventory.Product;
import com.optichain.logistics.network.NetworkGraph;
import com.optichain.logistics.network.Warehouse;
import com.optichain.logistics.optimization.LoadingOptimizer;
import com.optichain.logistics.optimization.Package;
import com.optichain.logistics.ordering.Order;
import com.optichain.logistics.ordering.OrderProcessor;

import java.util.ArrayList;
import java.util.List;

/**
 * Main application entry point to run a full logistics simulation.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- Logistics and Supply Chain Optimizer Simulation ---");

        // --- 1. SETUP ---
        System.out.println("\n[1] Initializing system components...");
        InventoryManager inventory = new InventoryManager(100);
        NetworkGraph network = new NetworkGraph();
        OrderProcessor orderProcessor = new OrderProcessor();
        LoadingOptimizer optimizer = new LoadingOptimizer();

        // --- 2. POPULATE INVENTORY & NETWORK ---
        System.out.println("[2] Populating inventory and warehouse network...");
        // Add products to inventory
        inventory.addProduct(new Product(101, "Laptop", 50, 1200));
        inventory.addProduct(new Product(102, "Mouse", 200, 25));
        inventory.addProduct(new Product(103, "Keyboard", 150, 75));
        inventory.addProduct(new Product(201, "Monitor", 80, 300));
        
        // Add NEW products to demonstrate flexibility
        inventory.addProduct(new Product(301, "Gaming Headset", 30, 150));
        inventory.addProduct(new Product(302, "Webcam", 45, 80));
        inventory.addProduct(new Product(303, "USB Hub", 100, 15));
        inventory.addProduct(new Product(304, "Wireless Charger", 25, 120));
        inventory.addProduct(new Product(305, "Bluetooth Speaker", 20, 200));

        // Add warehouses and routes to the network
        Warehouse delhi = new Warehouse(1, "Delhi Hub");
        Warehouse mumbai = new Warehouse(2, "Mumbai Port");
        Warehouse chennai = new Warehouse(3, "Chennai Central");
        Warehouse bangalore = new Warehouse(4, "Bangalore Tech Hub"); // NEW warehouse
        Warehouse hyderabad = new Warehouse(5, "Hyderabad Center");   // NEW warehouse
        
        network.addWarehouse(delhi);
        network.addWarehouse(mumbai);
        network.addWarehouse(chennai);
        network.addWarehouse(bangalore);
        network.addWarehouse(hyderabad);
        
        network.addRoute(delhi.getId(), mumbai.getId(), 100);
        network.addRoute(mumbai.getId(), chennai.getId(), 250);
        network.addRoute(delhi.getId(), chennai.getId(), 400);
        network.addRoute(delhi.getId(), bangalore.getId(), 300);  // NEW route
        network.addRoute(bangalore.getId(), hyderabad.getId(), 200); // NEW route
        network.addRoute(hyderabad.getId(), chennai.getId(), 150); // NEW route

        // --- 3. PROCESS ORDERS ---
        System.out.println("\n[3] Receiving and processing orders...");
        orderProcessor.addOrder(new Order(1, "Standard Customer A", 2));
        orderProcessor.addOrder(new Order(2, "Express Customer B", 1));
        orderProcessor.addOrder(new Order(3, "Standard Customer C", 2));
        
        // Add NEW orders
        orderProcessor.addOrder(new Order(4, "Premium Customer D", 1));
        orderProcessor.addOrder(new Order(5, "Bulk Customer E", 3));
        orderProcessor.addOrder(new Order(6, "Express Customer F", 1));

        System.out.println("  > Next order to process (peek): " + orderProcessor.peekNextOrder());
        Order processedOrder = orderProcessor.processNextOrder();
        System.out.println("  > Processing order: " + processedOrder);

        // --- 4. FIND SHORTEST DELIVERY ROUTE ---
        System.out.println("\n[4] Finding shortest delivery routes...");
        
        // Original route
        NetworkGraph.PathResult pathResult1 = network.findShortestPath(delhi.getId(), chennai.getId());
        if (pathResult1 != null) {
            System.out.println("  > Delhi to Chennai: " + pathResult1);
        }
        
        // NEW route demonstration
        NetworkGraph.PathResult pathResult2 = network.findShortestPath(delhi.getId(), hyderabad.getId());
        if (pathResult2 != null) {
            System.out.println("  > Delhi to Hyderabad: " + pathResult2);
        }

        // --- 5. OPTIMIZE TRUCK LOADING ---
        System.out.println("\n[5] Optimizing truck load for shipment...");
        List<Package> packages = new ArrayList<>();
        packages.add(new Package("Laptop", 4, 600));
        packages.add(new Package("Monitor", 6, 500));
        packages.add(new Package("Keyboard", 2, 250));
        packages.add(new Package("Mouse", 1, 150));
        
        // Add NEW packages
        packages.add(new Package("Gaming Headset", 1, 150));
        packages.add(new Package("Webcam", 1, 80));
        packages.add(new Package("USB Hub", 1, 15));
        packages.add(new Package("Wireless Charger", 1, 120));
        packages.add(new Package("Bluetooth Speaker", 2, 200));
        
        int truckCapacity = 10; // Increased capacity to show more optimization

        System.out.println("  > Available packages: " + packages);
        System.out.println("  > Truck capacity: " + truckCapacity + " kg");

        LoadingOptimizer.Result loadingResult = optimizer.maximizeValue(packages, truckCapacity);
        System.out.println("  > " + loadingResult);

        // --- 6. DEMONSTRATE INVENTORY OPERATIONS ---
        System.out.println("\n[6] Demonstrating inventory operations...");
        
        // Update product quantity
        inventory.updateProductQuantity(101, 45);
        Product updatedProduct = inventory.getProduct(101);
        System.out.println("  > Updated Laptop quantity: " + updatedProduct.getQuantity());
        
        // Add a new product dynamically
        Product newProduct = new Product(401, "Smart Watch", 15, 300);
        inventory.addProduct(newProduct);
        System.out.println("  > Added new product: " + newProduct);
        
        // Remove a product
        boolean removed = inventory.removeProduct(303);
        System.out.println("  > Removed USB Hub: " + removed);

        System.out.println("\n--- Simulation Complete ---");
    }
}