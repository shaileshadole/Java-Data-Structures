import java.util.ArrayList;

class Main {

    public static void solve(String name, ArrayList<Character> output, int index) {
        if (index >= name.length()) {
            System.out.println(new ArrayList<>(output)); // Print a copy to avoid shared state issues
            return;
        }

        // Exclude the current character and proceed
        solve(name, output, index + 1);

        // Include the current character and proceed
        output.add(name.charAt(index));
        solve(name, output, index + 1);

        // Backtrack: remove the last character added
        output.remove(output.size() - 1);
    }

    public static void main(String[] args) {
        System.out.println("Hello");

        String name = "abc";
        ArrayList<Character> output = new ArrayList<>();

        solve(name, output, 0);
    }
}
