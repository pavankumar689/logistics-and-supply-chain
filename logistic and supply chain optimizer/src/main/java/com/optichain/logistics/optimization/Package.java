package com.optichain.logistics.optimization;

/**
 * Represents a single package with a specific weight and value.
 * This is a simple data container (POJO) for the Knapsack problem.
 */
public class Package {

    private final String packageName;
    private final int weight;
    private final int value;

    public Package(String packageName, int weight, int value) {
        this.packageName = packageName;
        this.weight = weight;
        this.value = value;
    }

    public String getPackageName() {
        return packageName;
    }

    public int getWeight() {
        return weight;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Package{'" + packageName + '\'' +
               ", w=" + weight +
               ", v=" + value +
               '}';
    }
}