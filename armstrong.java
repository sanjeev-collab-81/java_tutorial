import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = n;
        int sum = 0;

        while (m > 0) {                
            int digit = m % 10;
            sum += digit * digit * digit;
            m = m / 10;
        }

        if (sum == n) {              
            System.out.println(n + " is an armstrong number");
        } else {
            System.out.println(n + " is not an armstrong number");
        }
        sc.close();
    }
}
