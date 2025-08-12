import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

// Import our custom classes
import com.optichain.logistics.inventory.InventoryManager;
import com.optichain.logistics.inventory.Product;
import com.optichain.logistics.network.NetworkGraph;
import com.optichain.logistics.network.Warehouse;
import com.optichain.logistics.optimization.LoadingOptimizer;
import com.optichain.logistics.optimization.Package;
import com.optichain.logistics.ordering.Order;
import com.optichain.logistics.ordering.OrderProcessor;

public class LogisticsApp extends JFrame {
    
    // Core components
    private InventoryManager inventoryManager;
    private NetworkGraph networkGraph;
    private OrderProcessor orderProcessor;
    private LoadingOptimizer loadingOptimizer;
    
    // UI Components
    private JTabbedPane tabbedPane;
    private JTable inventoryTable;
    private JTable ordersTable;
    private JTable warehousesTable;
    private JTextArea trackingArea;
    private JTextArea optimizationArea;
    
    // Input fields
    private JTextField productIdField, productNameField, quantityField, priceField;
    private JTextField orderIdField, customerNameField, priorityField;
    private JTextField warehouseIdField, warehouseNameField;
    private JTextField fromWarehouseField, toWarehouseField, distanceField;
    private JTextField truckCapacityField;
    
    public LogisticsApp() {
        // Initialize core components
        inventoryManager = new InventoryManager(100);
        networkGraph = new NetworkGraph();
        orderProcessor = new OrderProcessor();
        loadingOptimizer = new LoadingOptimizer();
        
        // Setup sample data
        setupSampleData();
        
        // Setup UI
        setupUI();
    }
    
    private void setupSampleData() {
        // Add sample products
        inventoryManager.addProduct(new Product(101, "Laptop", 50, 1200));
        inventoryManager.addProduct(new Product(102, "Mouse", 200, 25));
        inventoryManager.addProduct(new Product(103, "Keyboard", 150, 75));
        inventoryManager.addProduct(new Product(201, "Monitor", 80, 300));
        inventoryManager.addProduct(new Product(301, "Gaming Headset", 30, 150));
        
        // Add sample warehouses
        Warehouse delhi = new Warehouse(1, "Delhi Hub");
        Warehouse mumbai = new Warehouse(2, "Mumbai Port");
        Warehouse chennai = new Warehouse(3, "Chennai Central");
        Warehouse bangalore = new Warehouse(4, "Bangalore Tech Hub");
        
        networkGraph.addWarehouse(delhi);
        networkGraph.addWarehouse(mumbai);
        networkGraph.addWarehouse(chennai);
        networkGraph.addWarehouse(bangalore);
        
        networkGraph.addRoute(1, 2, 100);
        networkGraph.addRoute(2, 3, 250);
        networkGraph.addRoute(1, 3, 400);
        networkGraph.addRoute(1, 4, 300);
        
        // Add sample orders
        orderProcessor.addOrder(new Order(1, "Standard Customer A", 2));
        orderProcessor.addOrder(new Order(2, "Express Customer B", 1));
        orderProcessor.addOrder(new Order(3, "Premium Customer C", 1));
    }
    
    private void setupUI() {
        setTitle("Logistics and Supply Chain Optimizer");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        
        // Create tabs
        tabbedPane.addTab("Inventory Management", createInventoryPanel());
        tabbedPane.addTab("Order Management", createOrderPanel());
        tabbedPane.addTab("Warehouse Network", createWarehousePanel());
        tabbedPane.addTab("Route Optimization", createRoutePanel());
        tabbedPane.addTab("Loading Optimization", createLoadingPanel());
        tabbedPane.addTab("Tracking & Reports", createTrackingPanel());
        
        add(tabbedPane);
    }
    
    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Update Product"));
        
        productIdField = new JTextField();
        productNameField = new JTextField();
        quantityField = new JTextField();
        priceField = new JTextField();
        
        inputPanel.add(new JLabel("Product ID:"));
        inputPanel.add(productIdField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(productNameField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Quantity");
        JButton removeButton = new JButton("Remove Product");
        JButton refreshButton = new JButton("Refresh Table");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(refreshButton);
        
        // Table
        String[] columns = {"Product ID", "Name", "Quantity", "Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        inventoryTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        
        // Add components
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        // Add listeners
        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProductQuantity());
        removeButton.addActionListener(e -> removeProduct());
        refreshButton.addActionListener(e -> refreshInventoryTable());
        
        refreshInventoryTable();
        return panel;
    }
    
    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Order"));
        
        orderIdField = new JTextField();
        customerNameField = new JTextField();
        priorityField = new JTextField();
        
        inputPanel.add(new JLabel("Order ID:"));
        inputPanel.add(orderIdField);
        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(customerNameField);
        inputPanel.add(new JLabel("Priority (1=Express, 2=Standard):"));
        inputPanel.add(priorityField);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton addOrderButton = new JButton("Add Order");
        JButton processOrderButton = new JButton("Process Next Order");
        JButton viewOrdersButton = new JButton("View All Orders");
        JButton refreshButton = new JButton("Refresh Table");
        
        buttonPanel.add(addOrderButton);
        buttonPanel.add(processOrderButton);
        buttonPanel.add(viewOrdersButton);
        buttonPanel.add(refreshButton);
        
        // Table
        String[] columns = {"Order ID", "Customer", "Priority", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        ordersTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(ordersTable);
        
        // Add components
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        // Add listeners
        addOrderButton.addActionListener(e -> addOrder());
        processOrderButton.addActionListener(e -> processOrder());
        viewOrdersButton.addActionListener(e -> viewAllOrders());
        refreshButton.addActionListener(e -> refreshOrdersTable());
        
        refreshOrdersTable();
        return panel;
    }
    
    private JPanel createWarehousePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Warehouse"));
        
        warehouseIdField = new JTextField();
        warehouseNameField = new JTextField();
        
        inputPanel.add(new JLabel("Warehouse ID:"));
        inputPanel.add(warehouseIdField);
        inputPanel.add(new JLabel("Warehouse Name:"));
        inputPanel.add(warehouseNameField);
        
        // Route input panel
        JPanel routePanel = new JPanel(new GridLayout(2, 3, 5, 5));
        routePanel.setBorder(BorderFactory.createTitledBorder("Add Route"));
        
        fromWarehouseField = new JTextField();
        toWarehouseField = new JTextField();
        distanceField = new JTextField();
        
        routePanel.add(new JLabel("From Warehouse ID:"));
        routePanel.add(fromWarehouseField);
        routePanel.add(new JLabel("To Warehouse ID:"));
        routePanel.add(toWarehouseField);
        routePanel.add(new JLabel("Distance (km):"));
        routePanel.add(distanceField);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton addWarehouseButton = new JButton("Add Warehouse");
        JButton addRouteButton = new JButton("Add Route");
        JButton refreshButton = new JButton("Refresh Table");
        
        buttonPanel.add(addWarehouseButton);
        buttonPanel.add(addRouteButton);
        buttonPanel.add(refreshButton);
        
        // Table
        String[] columns = {"Warehouse ID", "Name", "Connected Routes"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        warehousesTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(warehousesTable);
        
        // Add components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(routePanel, BorderLayout.CENTER);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        // Add listeners
        addWarehouseButton.addActionListener(e -> addWarehouse());
        addRouteButton.addActionListener(e -> addRoute());
        refreshButton.addActionListener(e -> refreshWarehousesTable());
        
        refreshWarehousesTable();
        return panel;
    }
    
    private JPanel createRoutePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Find Shortest Route"));
        
        JTextField fromField = new JTextField();
        JTextField toField = new JTextField();
        
        inputPanel.add(new JLabel("From Warehouse ID:"));
        inputPanel.add(fromField);
        inputPanel.add(new JLabel("To Warehouse ID:"));
        inputPanel.add(toField);
        
        // Buttons
        JButton findRouteButton = new JButton("Find Shortest Route");
        
        // Results area
        JTextArea resultsArea = new JTextArea(10, 50);
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        
        findRouteButton.addActionListener(e -> {
            try {
                int from = Integer.parseInt(fromField.getText());
                int to = Integer.parseInt(toField.getText());
                
                NetworkGraph.PathResult result = networkGraph.findShortestPath(from, to);
                if (result != null) {
                    resultsArea.setText("Shortest Route Found:\n" + result.toString());
                } else {
                    resultsArea.setText("No route found between warehouses " + from + " and " + to);
                }
            } catch (NumberFormatException ex) {
                resultsArea.setText("Please enter valid warehouse IDs");
            }
        });
        
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(findRouteButton, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createLoadingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Loading Optimization"));
        
        truckCapacityField = new JTextField("10");
        
        inputPanel.add(new JLabel("Truck Capacity (kg):"));
        inputPanel.add(truckCapacityField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));
        
        // Buttons
        JButton optimizeButton = new JButton("Optimize Loading");
        
        // Results area
        optimizationArea = new JTextArea(15, 50);
        optimizationArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(optimizationArea);
        
        optimizeButton.addActionListener(e -> optimizeLoading());
        
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(optimizeButton, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createTrackingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton inventoryReportButton = new JButton("Inventory Report");
        JButton orderReportButton = new JButton("Order Report");
        JButton networkReportButton = new JButton("Network Report");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(inventoryReportButton);
        buttonPanel.add(orderReportButton);
        buttonPanel.add(networkReportButton);
        buttonPanel.add(clearButton);
        
        // Tracking area
        trackingArea = new JTextArea(20, 60);
        trackingArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(trackingArea);
        
        // Add listeners
        inventoryReportButton.addActionListener(e -> generateInventoryReport());
        orderReportButton.addActionListener(e -> generateOrderReport());
        networkReportButton.addActionListener(e -> generateNetworkReport());
        clearButton.addActionListener(e -> trackingArea.setText(""));
        
        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // Action methods
    private void addProduct() {
        try {
            int id = Integer.parseInt(productIdField.getText());
            String name = productNameField.getText();
            int quantity = Integer.parseInt(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());
            
            Product product = new Product(id, name, quantity, price);
            inventoryManager.addProduct(product);
            
            JOptionPane.showMessageDialog(this, "Product added successfully!");
            clearInventoryFields();
            refreshInventoryTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for ID, quantity, and price");
        }
    }
    
    private void updateProductQuantity() {
        try {
            int id = Integer.parseInt(productIdField.getText());
            int quantity = Integer.parseInt(quantityField.getText());
            
            inventoryManager.updateProductQuantity(id, quantity);
            JOptionPane.showMessageDialog(this, "Product quantity updated!");
            clearInventoryFields();
            refreshInventoryTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers");
        }
    }
    
    private void removeProduct() {
        try {
            int id = Integer.parseInt(productIdField.getText());
            boolean removed = inventoryManager.removeProduct(id);
            if (removed) {
                JOptionPane.showMessageDialog(this, "Product removed successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Product not found!");
            }
            clearInventoryFields();
            refreshInventoryTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid product ID");
        }
    }
    
    private void addOrder() {
        try {
            int id = Integer.parseInt(orderIdField.getText());
            String customer = customerNameField.getText();
            int priority = Integer.parseInt(priorityField.getText());
            
            Order order = new Order(id, customer, priority);
            orderProcessor.addOrder(order);
            
            JOptionPane.showMessageDialog(this, "Order added successfully!");
            clearOrderFields();
            refreshOrdersTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for ID and priority");
        }
    }
    
    private void processOrder() {
        Order order = orderProcessor.processNextOrder();
        if (order != null) {
            JOptionPane.showMessageDialog(this, "Processing order: " + order.toString());
        } else {
            JOptionPane.showMessageDialog(this, "No orders to process!");
        }
        refreshOrdersTable();
    }
    
    private void viewAllOrders() {
        StringBuilder sb = new StringBuilder();
        sb.append("All Orders:\n");
        // This would need to be implemented in OrderProcessor
        sb.append("Order processing queue is empty or not accessible");
        JOptionPane.showMessageDialog(this, sb.toString());
    }
    
    private void addWarehouse() {
        try {
            int id = Integer.parseInt(warehouseIdField.getText());
            String name = warehouseNameField.getText();
            
            Warehouse warehouse = new Warehouse(id, name);
            networkGraph.addWarehouse(warehouse);
            
            JOptionPane.showMessageDialog(this, "Warehouse added successfully!");
            clearWarehouseFields();
            refreshWarehousesTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid warehouse ID");
        }
    }
    
    private void addRoute() {
        try {
            int from = Integer.parseInt(fromWarehouseField.getText());
            int to = Integer.parseInt(toWarehouseField.getText());
            int distance = Integer.parseInt(distanceField.getText());
            
            networkGraph.addRoute(from, to, distance);
            
            JOptionPane.showMessageDialog(this, "Route added successfully!");
            clearRouteFields();
            refreshWarehousesTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers");
        }
    }
    
    private void optimizeLoading() {
        try {
            int capacity = Integer.parseInt(truckCapacityField.getText());
            
            List<Package> packages = new ArrayList<>();
            packages.add(new Package("Laptop", 4, 600));
            packages.add(new Package("Monitor", 6, 500));
            packages.add(new Package("Keyboard", 2, 250));
            packages.add(new Package("Mouse", 1, 150));
            packages.add(new Package("Gaming Headset", 1, 150));
            packages.add(new Package("Webcam", 1, 80));
            
            LoadingOptimizer.Result result = loadingOptimizer.maximizeValue(packages, capacity);
            
            optimizationArea.setText("Loading Optimization Results:\n\n" + result.toString());
        } catch (NumberFormatException ex) {
            optimizationArea.setText("Please enter a valid truck capacity");
        }
    }
    
    private void generateInventoryReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== INVENTORY REPORT ===\n\n");
        report.append("Total Products: ").append(inventoryManager.getProductCount()).append("\n\n");
        
        // Get all products and display details
        java.util.List<Product> products = inventoryManager.getAllProducts();
        report.append("Product Details:\n");
        report.append("ID\tName\t\tQuantity\tPrice\n");
        report.append("----------------------------------------\n");
        for (Product product : products) {
            report.append(String.format("%d\t%-15s\t%d\t\t%.2f\n", 
                product.getProductID(), 
                product.getName(), 
                product.getQuantity(), 
                product.getPrice()));
        }
        
        trackingArea.setText(report.toString());
    }
    
    private void generateOrderReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== ORDER REPORT ===\n\n");
        report.append("Orders processed: ").append(orderProcessor.getProcessedOrderCount()).append("\n");
        report.append("Orders in queue: ").append(orderProcessor.getQueueSize()).append("\n\n");
        
        trackingArea.setText(report.toString());
    }
    
    private void generateNetworkReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== NETWORK REPORT ===\n\n");
        report.append("Total Warehouses: ").append(networkGraph.getWarehouseCount()).append("\n");
        report.append("Total Routes: ").append(networkGraph.getRouteCount()).append("\n\n");
        
        // Get all warehouses and display details
        java.util.List<Warehouse> warehouses = networkGraph.getAllWarehouses();
        report.append("Warehouse Details:\n");
        report.append("ID\tName\n");
        report.append("------------------\n");
        for (Warehouse warehouse : warehouses) {
            report.append(String.format("%d\t%s\n", warehouse.getId(), warehouse.getName()));
        }
        
        trackingArea.setText(report.toString());
    }
    
    // Helper methods
    private void clearInventoryFields() {
        productIdField.setText("");
        productNameField.setText("");
        quantityField.setText("");
        priceField.setText("");
    }
    
    private void clearOrderFields() {
        orderIdField.setText("");
        customerNameField.setText("");
        priorityField.setText("");
    }
    
    private void clearWarehouseFields() {
        warehouseIdField.setText("");
        warehouseNameField.setText("");
    }
    
    private void clearRouteFields() {
        fromWarehouseField.setText("");
        toWarehouseField.setText("");
        distanceField.setText("");
    }
    
    private void refreshInventoryTable() {
        DefaultTableModel model = (DefaultTableModel) inventoryTable.getModel();
        model.setRowCount(0);
        
        // Get all products from inventory manager
        java.util.List<Product> products = inventoryManager.getAllProducts();
        for (Product product : products) {
            model.addRow(new Object[]{
                product.getProductID(),
                product.getName(),
                product.getQuantity(),
                product.getPrice()
            });
        }
    }
    
    private void refreshOrdersTable() {
        DefaultTableModel model = (DefaultTableModel) ordersTable.getModel();
        model.setRowCount(0);
        
        // This would need to be implemented to get all orders
        model.addRow(new Object[]{1, "Standard Customer A", 2, "Pending"});
        model.addRow(new Object[]{2, "Express Customer B", 1, "Processing"});
    }
    
    private void refreshWarehousesTable() {
        DefaultTableModel model = (DefaultTableModel) warehousesTable.getModel();
        model.setRowCount(0);
        
        // Get all warehouses from network graph
        java.util.List<Warehouse> warehouses = networkGraph.getAllWarehouses();
        for (Warehouse warehouse : warehouses) {
            model.addRow(new Object[]{
                warehouse.getId(),
                warehouse.getName(),
                "Connected to other warehouses"
            });
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LogisticsApp().setVisible(true);
        });
    }
} 