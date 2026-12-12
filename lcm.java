public class lcm {
    public static void main(String[] args) {
        int a = 12, b = 18;
        
        // Start checking from the larger number
        int lcm = (a > b) ? a : b;

        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                System.out.println("LCM: " + lcm); // Output: 36
                break;
            }
            lcm++;
        }
    }
}
