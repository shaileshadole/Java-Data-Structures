//Ruchir Sir Problems

public class Main7 {
    public static void main(String[] args) {
        
        int count = 0;
        double target = 100;
        double jump = 0;
        double covered = 0;
        double remaining = 100;

        while(count < 100 || remaining > 0.0000000000001){     
            jump = remaining / 2;
            covered = covered + jump;
            remaining = remaining - jump;
            System.out.println("\n\n\nJump is of Distance " + jump);
            System.out.println("Distance Covered is " + covered);
            System.out.println("Remaining Distance is " + remaining);
            System.out.println((count++ + 1) + "th Jump");
        }
    }
}
