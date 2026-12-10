import java.util.Scanner;
public class posneg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age");
        int num = sc.nextInt();

        if(num>0){
            System.out.println("POSTIVE");   
        }else{
            System.out.println("NEGATIVE");
        }

    sc.close();
    }
    
}
