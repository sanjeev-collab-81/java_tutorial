import java.util.Scanner;
public class conditional {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER YOUR MARKS");
        int marks = sc.nextInt();
        String grade = (marks>=35) ? "PASS" : "FAIL";
        System.out.println(grade);
        sc.close();
    }
    
}
