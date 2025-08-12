package com.optichain.logistics.optimization;

import java.util.ArrayList;
import java.util.List;

/**
 * Solves the 0/1 Knapsack problem using dynamic programming to determine
 * the optimal set of packages to load onto a truck to maximize value.
 */
public class LoadingOptimizer {

    /**
     * A nested class to hold the result of the optimization.
     */
    public static class Result {
        public final int maxValue;
        public final List<Package> includedPackages;

        public Result(int maxValue, List<Package> includedPackages) {
            this.maxValue = maxValue;
            this.includedPackages = includedPackages;
        }

        @Override
        public String toString() {
            return "Optimization Result:\n" +
                   "Max Value = " + maxValue + "\n" +
                   "Included Packages = " + includedPackages;
        }
    }

    /**
     * Calculates the maximum value of packages that can be included in a shipment
     * without exceeding the weight capacity.
     *
     * @param packages A list of available packages.
     * @param capacity The maximum weight capacity of the truck.
     * @return A Result object containing the max value and the list of packages.
     */
    public Result maximizeValue(List<Package> packages, int capacity) {
        int n = packages.size();
        // dp[i][w] will be the maximum value that can be obtained with a weight limit of w
        // using the first i packages.
        int[][] dp = new int[n + 1][capacity + 1];

        // Build table dp[][] in bottom-up manner
        for (int i = 1; i <= n; i++) {
            Package currentPackage = packages.get(i - 1);
            int weight = currentPackage.getWeight();
            int value = currentPackage.getValue();

            for (int w = 1; w <= capacity; w++) {
                // If the current package's weight is more than the capacity 'w',
                // it cannot be included. So, the result is the same as without this package.
                if (weight > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    // We have two choices:
                    // 1. Don't include the current package: value is dp[i-1][w]
                    // 2. Include the current package: value is its value + the value of remaining capacity
                    // We take the maximum of these two choices.
                    int valueWithoutCurrent = dp[i - 1][w];
                    int valueWithCurrent = value + dp[i - 1][w - weight];
                    dp[i][w] = Math.max(valueWithoutCurrent, valueWithCurrent);
                }
            }
        }

        int maxValue = dp[n][capacity];
        List<Package> includedPackages = new ArrayList<>();

        // Backtrack to find which packages were included
        int w = capacity;
        for (int i = n; i > 0 && maxValue > 0; i--) {
            // If the result came from the table without this item, then this item wasn't included.
            if (dp[i][w] != dp[i - 1][w]) {
                Package includedPackage = packages.get(i - 1);
                includedPackages.add(includedPackage);
                // Reduce capacity by the weight of the included package
                w -= includedPackage.getWeight();
            }
        }

        return new Result(maxValue, includedPackages);
    }
}