package com.optichain.logistics.ordering;

/**
 * Represents a customer order with a specific priority.
 * This class implements the Comparable interface to allow objects
 * to be ordered based on their priority in a PriorityQueue.
 */
public class Order implements Comparable<Order> {

    private int orderId;
    private String customerName;
    private int priority; // Lower number means higher priority

    /**
     * Constructs a new Order.
     *
     * @param orderId      The unique ID of the order.
     * @param customerName The name of the customer.
     * @param priority     The priority level (e.g., 1 for Express, 2 for Standard).
     */
    public Order(int orderId, String customerName, int priority) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.priority = priority;
    }

    // --- Getters and Setters ---

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    /**
     * Compares this order with another order based on priority.
     * This method is required by the Comparable interface and is used
     * by the PriorityQueue to determine the order of elements.
     *
     * @param other The other Order object to compare against.
     * @return a negative integer, zero, or a positive integer as this object
     * is less than, equal to, or greater than the specified object.
     */
    @Override
    public int compareTo(Order other) {
        // Integer.compare returns -1, 0, or 1.
        // This will correctly sort orders so that the one with the
        // smallest priority number is considered the "highest" priority.
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "Order{" +
               "id=" + orderId +
               ", customer='" + customerName + '\'' +
               ", priority=" + priority +
               '}';
    }
}