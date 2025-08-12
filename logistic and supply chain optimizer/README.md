# Logistics and Supply Chain Optimizer

A comprehensive Java application for managing logistics and supply chain operations with a user-friendly GUI interface.

## Features

### 1. Inventory Management
- Add new products with ID, name, quantity, and price
- Update product quantities
- Remove products from inventory
- View all products in a table format
- Real-time inventory tracking

### 2. Order Management
- Add new orders with customer details and priority levels
- Process orders based on priority (1=Express, 2=Standard)
- View order queue and processing status
- Order tracking and management

### 3. Warehouse Network
- Add new warehouses to the network
- Create routes between warehouses with distances
- View warehouse network topology
- Network connectivity management

### 4. Route Optimization
- Find shortest paths between warehouses
- Optimize delivery routes
- Distance calculation and path visualization
- Route planning tools

### 5. Loading Optimization
- Optimize truck loading for maximum value
- Knapsack algorithm implementation
- Package weight and value optimization
- Loading capacity management

### 6. Tracking & Reports
- Generate inventory reports
- Order processing reports
- Network analysis reports
- Real-time system monitoring

## How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Windows operating system (for batch file)

### Running the Application

1. **Using the batch file (Windows):**
   ```
   run.bat
   ```

2. **Manual compilation and execution:**
   ```bash
   # Create bin directory
   mkdir bin
   
   # Compile all Java files
   javac -d bin -cp "src/main/java" src/main/java/com/optichain/logistics/*.java src/main/java/com/optichain/logistics/*/*.java LogisticsApp.java
   
   # Run the application
   java -cp "bin;src/main/java" LogisticsApp
   ```

## Application Structure

```
logistic and supply chain optimizer/
├── LogisticsApp.java          # Main GUI application
├── run.bat                    # Windows batch file to run the app
├── README.md                  # This file
└── src/main/java/com/optichain/logistics/
    ├── inventory/             # Inventory management classes
    │   ├── Product.java
    │   ├── InventoryManager.java
    │   ├── AVLTree.java
    │   └── HashTable.java
    ├── ordering/              # Order processing classes
    │   ├── Order.java
    │   └── OrderProcessor.java
    ├── network/               # Network and routing classes
    │   ├── Warehouse.java
    │   └── NetworkGraph.java
    └── optimization/          # Optimization algorithms
        ├── Package.java
        └── LoadingOptimizer.java
```

## Usage Guide

### Adding Products
1. Go to the "Inventory Management" tab
2. Enter Product ID, Name, Quantity, and Price
3. Click "Add Product"

### Managing Orders
1. Go to the "Order Management" tab
2. Enter Order ID, Customer Name, and Priority
3. Click "Add Order"
4. Use "Process Next Order" to handle orders

### Warehouse Network
1. Go to the "Warehouse Network" tab
2. Add warehouses with ID and name
3. Create routes between warehouses with distances
4. View the network topology

### Route Optimization
1. Go to the "Route Optimization" tab
2. Enter source and destination warehouse IDs
3. Click "Find Shortest Route"
4. View the optimal path and distance

### Loading Optimization
1. Go to the "Loading Optimization" tab
2. Set truck capacity
3. Click "Optimize Loading"
4. View the optimal package selection

### Reports
1. Go to the "Tracking & Reports" tab
2. Click on any report button to generate reports
3. View detailed system information

## Technical Details

- **Data Structures Used:**
  - AVL Tree for product management
  - Hash Table for fast product lookup
  - Priority Queue for order processing
  - Graph algorithms for route optimization
  - Dynamic programming for loading optimization

- **Algorithms Implemented:**
  - Dijkstra's algorithm for shortest path
  - Knapsack algorithm for loading optimization
  - AVL tree balancing
  - Hash table collision resolution

## Sample Data

The application comes with pre-loaded sample data:
- Products: Laptop, Mouse, Keyboard, Monitor, Gaming Headset
- Warehouses: Delhi Hub, Mumbai Port, Chennai Central, Bangalore Tech Hub
- Sample routes and orders

You can modify, add, or remove this data through the GUI interface. 