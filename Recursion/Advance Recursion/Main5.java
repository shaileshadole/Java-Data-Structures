// recursion advance 
//video 3 question number 3 guest problem

public class Main5 {

    public static int inviteGuests(int n) {
        // Base Cases
        if (n == 0 || n == 1) {
            return 1;
        }
        
        // Recursive Relation
        return inviteGuests(n - 1) + (n - 1) * inviteGuests(n - 2);
    }

    public static void main(String[] args) {
        int n = 5; // Number of guests
        System.out.println("Ways to invite " + n + " guests: " + inviteGuests(n));
    }
}

