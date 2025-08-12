//print all subset on n natural numbers using backtracking

import java.util.ArrayList;
import java.util.List;

public class Main6 {
    
    // Recursive function to generate subsets
    public static void generateSubsets(int n, int current, List<Integer> subset) {
        // If current number exceeds n, print the current subset
        if (current > n) {
            System.out.println(subset);
            return;
        }  
        
        // Include the current number
        subset.add(current);
        generateSubsets(n, current + 1, subset);
        
        // Exclude the current number
        subset.remove(subset.size() - 1);
        generateSubsets(n, current + 1, subset);
    }
    
    // Function to print all subsets of first n natural numbers
    public static void printSubsets(int n) {
        List<Integer> subset = new ArrayList<>();
        generateSubsets(n, 1, subset);
    }

    public static void main(String[] args) {
        int n = 3; // You can change the value of n
        printSubsets(n);
    }
}
