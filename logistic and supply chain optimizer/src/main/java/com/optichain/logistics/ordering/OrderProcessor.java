package com.optichain.logistics.ordering;

import java.util.PriorityQueue;

/**
 * Manages incoming customer orders using a PriorityQueue.
 * This ensures that orders with a higher priority (lower priority number)
 * are processed first.
 */
public class OrderProcessor {

    private final PriorityQueue<Order> orderQueue;

    /**
     * Constructs a new OrderProcessor.
     */
    public OrderProcessor() {
        // Initializes a min-heap based PriorityQueue.
        // It will use the 'compareTo' method of the Order class to determine priority.
        this.orderQueue = new PriorityQueue<>();
    }

    /**
     * Adds a new order to the processing queue.
     *
     * @param order The order to be added.
     */
    public void addOrder(Order order) {
        orderQueue.add(order);
    }

    /**
     * Retrieves and removes the next highest-priority order from the queue.
     *
     * @return The highest-priority order, or null if the queue is empty.
     */
    public Order processNextOrder() {
        // poll() retrieves and removes the head of the queue (the element with the highest priority).
        return orderQueue.poll();
    }

    /**
     * Peeks at the next highest-priority order without removing it from the queue.
     *
     * @return The highest-priority order, or null if the queue is empty.
     */
    public Order peekNextOrder() {
        // peek() retrieves but does not remove the head of the queue.
        return orderQueue.peek();
    }

    /**
     * Checks if there are any orders waiting to be processed.
     *
     * @return true if the queue is not empty, false otherwise.
     */
    public boolean hasOrders() {
        return !orderQueue.isEmpty();
    }
    
    /**
     * Get the number of orders in the queue
     */
    public int getQueueSize() {
        return orderQueue.size();
    }
    
    /**
     * Get the number of processed orders (this would need to be tracked)
     */
    public int getProcessedOrderCount() {
        // For simplicity, return a default value
        // In a real implementation, this would track processed orders
        return 0;
    }
}