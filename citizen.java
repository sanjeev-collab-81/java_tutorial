import java.util.Scanner;
public class citizen {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your age");
        int age = sc.nextInt();

        System.out.println("are you citizen");
        boolean citizen = sc.nextBoolean();

        if(age>=18){
            System.out.println("Eligible to vote");
            if(citizen = true){
                System.out.println("you can vote");
            }else{
                System.out.println("you cannot vote");
            }
        }else{
            System.out.println("not eligible to vote");
        }
    sc.close();
    }
}
