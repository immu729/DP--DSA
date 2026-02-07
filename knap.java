// import java.util.*;

// Simple recursive implementation of 0/1 Knapsack
public class knap {

    /**
     * Recursively computes the maximum value that can be carried in a knapsack of capacity W
     * using the first n items.
     *
     * @param wt array of item weights
     * @param val array of item values
     * @param W remaining capacity of the knapsack
     * @param n number of items considered (we consider items indexed 0..n-1)
     * @return maximum value possible with given capacity and items
     */
    public static int knapsack(int wt[], int val[], int W, int n){
        // Base case: no items left or no remaining capacity
        if(n == 0 || W == 0){
            return 0;
        }

        // If the weight of the nth item is less than or equal to the remaining capacity,
        // we have two choices: include it or exclude it.
        if(wt[n - 1] <= W){
            // Include current item: add its value and solve for remaining capacity and items
            int ans1 = val[n - 1] + knapsack(wt, val, W - wt[n - 1], n - 1);

            // Exclude current item: solve for same capacity but without this item
            int ans2 = knapsack(wt, val, W, n - 1);

            // Return the better of the two choices
            return Math.max(ans1, ans2);
        } else {
            // If current item's weight exceeds remaining capacity, we must exclude it
            return knapsack(wt, val, W, n - 1);
        }
    }

    public static void main (String args[]){
        // Values (profits) of items
        int val[] = {15, 14, 10, 45, 30};
        // Corresponding weights of items
        int wt[]  = {2,  5,  1,  3,  4};
        // Knapsack capacity
        int W = 7;

        int n = val.length;

        // Compute maximum value using recursive solution
        int maxValue = knapsack(wt, val, W, n);

        System.out.println("The maximum value in Knapsack is: " + maxValue);
    }

    /*
     * Note:
     * - This is the exponential-time recursive solution (2^n in worst case).
     * - For larger inputs, consider dynamic programming (memoization or tabulation)
     *   to get polynomial time complexity (O(n * W)).
     */
}
