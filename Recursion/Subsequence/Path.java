import java.util.ArrayList;

class Path {
    
    // Recursive function to find paths to reach the target sum
    public static void findPaths(int currentSum, int targetSum, ArrayList<Integer> path) {
        
        System.out.println("\nCurrent call Stats");
        System.out.println(currentSum + "  " + targetSum + "  " + path + "\n\n");
        
        // Base case: If current sum matches the target, print the path
        if (currentSum == targetSum) {
            // System.out.println(path);
            return;
        }

        // If current sum exceeds the target, stop exploring this path
        if (currentSum > targetSum) {
            return;
        }

        // Choose to add 1
        path.add(1);
        findPaths(currentSum + 1, targetSum, path);
        System.out.println("\nJust after 1st funtion");
        System.out.println(currentSum + "  " + targetSum + "  " + path + "\n\n");
        path.remove(path.size() - 1); // Backtrack: remove 1 after exploring this path

        // Choose to add 2
        path.add(2);
        findPaths(currentSum + 2, targetSum, path);
        System.out.println("\nJust after 2st funtion");
        System.out.println(currentSum + "  " + targetSum + "  " + path + "\n\n");
        path.remove(path.size() - 1); // Backtrack: remove 2 after exploring this path
    }

    public static void main(String[] args) {
        int targetSum = 3;
        ArrayList<Integer> path = new ArrayList<>();
        findPaths(0, targetSum, path); // Start from sum 0 and an empty path
    }
}
