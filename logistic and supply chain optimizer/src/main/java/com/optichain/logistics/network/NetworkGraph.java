package com.optichain.logistics.network;

import java.util.*;


public class NetworkGraph {

    
    private static class Edge {
        int destinationId;
        double weight; 

        Edge(int destinationId, double weight) {
            this.destinationId = destinationId;
            this.weight = weight;
        }
    }
    
    
    public static class PathResult {
        public final List<Warehouse> path;
        public final double totalDistance;

        PathResult(List<Warehouse> path, double totalDistance) {
            this.path = path;
            this.totalDistance = totalDistance;
        }

        @Override
        public String toString() {
            StringBuilder pathString = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                pathString.append(path.get(i).getName());
                if (i < path.size() - 1) {
                    pathString.append(" -> ");
                }
            }
            return "Path: " + pathString + "\nTotal Distance: " + totalDistance;
        }
    }

    private final Map<Integer, Warehouse> warehouses; 
    private final Map<Integer, List<Edge>> adjacencyList; 

    public NetworkGraph() {
        this.warehouses = new HashMap<>();
        this.adjacencyList = new HashMap<>();
    }

    
    public void addWarehouse(Warehouse warehouse) {
        warehouses.put(warehouse.getId(), warehouse);
        adjacencyList.putIfAbsent(warehouse.getId(), new ArrayList<>());
    }

    
    public void addRoute(int sourceId, int destinationId, double weight) {
        if (!warehouses.containsKey(sourceId) || !warehouses.containsKey(destinationId)) {
            throw new IllegalArgumentException("Source or destination warehouse not found in the network.");
        }
        adjacencyList.get(sourceId).add(new Edge(destinationId, weight));
    }

    
    public PathResult findShortestPath(int startId, int endId) {
       
        Map<Integer, Double> distances = new HashMap<>();
        
        PriorityQueue<Map.Entry<Integer, Double>> pq = new PriorityQueue<>(Map.Entry.comparingByValue());
        
        Map<Integer, Integer> previousNodes = new HashMap<>();

       
        for (Integer warehouseId : warehouses.keySet()) {
            distances.put(warehouseId, Double.POSITIVE_INFINITY);
        }
        
       
        distances.put(startId, 0.0);
        pq.add(new AbstractMap.SimpleEntry<>(startId, 0.0));

        while (!pq.isEmpty()) {
            int currentId = pq.poll().getKey();

            if (currentId == endId) break; 

            
            for (Edge edge : adjacencyList.getOrDefault(currentId, Collections.emptyList())) {
                double newDist = distances.get(currentId) + edge.weight;

                if (newDist < distances.get(edge.destinationId)) {
                    distances.put(edge.destinationId, newDist);
                    previousNodes.put(edge.destinationId, currentId);
                    pq.add(new AbstractMap.SimpleEntry<>(edge.destinationId, newDist));
                }
            }
        }
        
      
        List<Warehouse> path = new ArrayList<>();
        Integer current = endId;
       
        if(previousNodes.get(current) == null && current != startId){
            return null;
        }

        while (current != null) {
            path.add(warehouses.get(current));
            current = previousNodes.get(current);
        }
        Collections.reverse(path);
        
        
        if (path.isEmpty() || path.get(0).getId() != startId) {
            return null;
        }

        return new PathResult(path, distances.get(endId));
    }
    
    /**
     * Get the total number of warehouses
     */
    public int getWarehouseCount() {
        return warehouses.size();
    }
    
    /**
     * Get the total number of routes
     */
    public int getRouteCount() {
        int count = 0;
        for (List<Edge> edges : adjacencyList.values()) {
            count += edges.size();
        }
        return count;
    }
    
    /**
     * Get all warehouses
     */
    public java.util.List<Warehouse> getAllWarehouses() {
        return new ArrayList<>(warehouses.values());
    }
}